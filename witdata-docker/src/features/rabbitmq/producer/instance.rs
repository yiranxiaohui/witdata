use crate::features::rabbitmq::model::{Handle, HandleStatus};
use crate::features::rabbitmq::{consumer, create_queue, RABBITMQ_CONN};
use lapin::{BasicProperties, Channel, Connection};
use std::sync::{Arc, OnceLock};
use lapin::options::{BasicConsumeOptions, BasicPublishOptions};
use lapin::types::FieldTable;
use log::{error, info};
use tokio::sync::Mutex;
use crate::config;

pub static INSTANCE_CHANNEL: OnceLock<Arc<Mutex<InstanceChannel>>> = OnceLock::new();
#[derive(Debug)]
struct InstanceChannel {
    pub channel: Channel
}

pub async fn init() {
    if let Ok(channel) = create_channel().await {
        match INSTANCE_CHANNEL.get() {
            None => {
                INSTANCE_CHANNEL.set(Arc::new(Mutex::new(InstanceChannel {channel}))).expect("设置HEALTH_CHANNEL失败！");
            }
            Some(instance_channel) => {
                let mut lock = instance_channel.lock().await;
                lock.channel = channel;
            }
        }
        subscribe().await;
        info!("InstanceChannel初始化成功！");
        match on_error().await {
            Ok(_) => {}
            Err(err) => {

            }
        }
    }
}

pub async fn create_channel() -> Result<Channel, String>{
    if let Some(conn) = RABBITMQ_CONN.get() {
        let conn = &conn.lock().await.connection;
        match conn.create_channel().await {
            Ok(channel) => {
                return Ok(channel);
            }
            Err(err) => {
                error!("为Instance创建Channel失败!");
                error!("error => {}", err);
            }
        };
    }
    Err(String::new())
}

pub async fn on_error() -> Result<(), String>{
    let mut is_stop = false;
    if let Some(channel) = INSTANCE_CHANNEL.get() {
        let channel = &channel.lock().await.channel;
        channel.on_error(move |err| {
            info!("error => {}", err);
            is_stop = true;
        });
    }
    while !&is_stop {}
    Err(String::new())
}

pub async fn send(queue_name: &str, handle_status: HandleStatus) {
    if let Some(channel) = INSTANCE_CHANNEL.get() {
        let channel = &channel.lock().await.channel;
        if let Ok(data) = serde_json::to_string(&handle_status) {
            match channel.basic_publish("",
                                        queue_name,
                                        BasicPublishOptions::default(),
                                        data.as_bytes(),
                                        BasicProperties::default()
            ).await {
                Ok(_) => {
                    info!("发送ID = {}的消息成功！", handle_status.id);
                }
                Err(err) => {
                    error!("发送ID = {}的消息失败！", handle_status.id);
                    error!("error = {}", err);
                }
            }
        }
    }
}

pub async fn subscribe() {
    if let Some(channel) = INSTANCE_CHANNEL.get() {
        let config = config::init();
        let instance_id = config.instance_id;
        if let Some(instance_id) = instance_id {
            let channel = &channel.lock().await.channel;
            let queue_name = format!("/instance/{}", instance_id);
            create_queue(&channel, queue_name.clone()).await.expect("创建队列失败！");
            let consumer = channel.basic_consume(
                queue_name.clone().as_str(),
                "",
                BasicConsumeOptions::default(),
                FieldTable::default()
            ).await.expect("创建消费者失败！");
            info!("订阅{}成功！", queue_name);
            consumer.set_delegate(consumer::InstanceConsumer);
        }
    }
}