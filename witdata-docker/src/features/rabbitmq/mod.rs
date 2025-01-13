mod consumer;
mod model;
mod display;
mod producer;

use std::error::Error;
use std::future::Future;
use std::pin::Pin;
use std::sync::{Arc, OnceLock};
use std::time::Duration;
use futures::future::err;
use lapin::{Channel, Connection, Consumer, ConsumerDelegate, Queue};
use lapin::message::DeliveryResult;
use lapin::options::{BasicAckOptions, BasicConsumeOptions, QueueDeclareOptions};
use lapin::types::FieldTable;
use log::{debug, error, info};
use tokio::signal::ctrl_c;
use tokio::spawn;
use tokio::sync::{Mutex, MutexGuard};
use tokio::time::sleep;
use crate::config;
use crate::features::rabbitmq::model::{Handle, HandleStatus};
use crate::features::rabbitmq::producer::health;
use crate::features::rabbitmq::producer::instance;
use crate::features::rabbitmq::producer::send;
use crate::model::instance::Instance;

pub static RABBITMQ_CONN: OnceLock<Arc<Mutex<RabbitConnection>>> = OnceLock::new();
#[derive(Debug)]
pub struct RabbitConnection {
    pub connection: Connection
}

pub async fn init() {
    loop {
        set_conn().await;
        if check_instance_id().await {
            // health::init().await;
            instance::init().await;
        }
        info!("重新连接中！");
        sleep(Duration::from_secs(30)).await;
    }
}

pub async fn subscribe(connection: &Connection, instance_id: i64) -> Result<(), String> {
    if let Ok(channel) = connection.create_channel().await {
        let queue_name = format!("/instance/{}", instance_id);
        create_queue(&channel, queue_name.clone()).await?;
        let consumer = channel.basic_consume(
            queue_name.clone().as_str(),
            "",
            BasicConsumeOptions::default(),
            FieldTable::default()
        ).await.expect("创建消费者失败！");
        info!("订阅{}成功！", queue_name);
        consumer.set_delegate(consumer::InstanceConsumer);
        return Ok(())
    }
    Err(String::new())
}

pub async fn create_queue(channel: &Channel, queue_name: String) -> Result<(), String> {
    match channel.queue_declare(queue_name.as_str(),
                          QueueDeclareOptions::default(),
                          FieldTable::default()
    ).await {
        Ok(ok) => {
            debug!("创建Queue成功！");
            Ok(())
        }
        Err(err) => {
            error!("声明队列{}失败！", queue_name);
            error!("error => {}", err);
            Err(String::new())
        }
    }
}

pub async fn check_instance_id() -> bool {
    let config = config::init();
    let instance_id = config.instance_id;
    match instance_id {
        None => {
            get_instance_id().await.expect("获取失败！");
            false
        }
        Some(instance_id) => {
            true
        }
    }
}

pub async fn get_instance_id() -> Result<(), String>{
    if let Some(conn) = RABBITMQ_CONN.get() {
        debug!("获取Connection中！");
        let conn = &conn.lock().await.connection;
        debug!("获取Connection成功！");
        if let Ok(channel) = conn.create_channel().await {
            debug!("创建Channel成功！");
            let queue_name = "/instance/0";
            create_queue(&channel, queue_name.to_string()).await?;
            subscribe(&conn, 0).await?;
            let handle_status = HandleStatus::new(0, Handle::RegisterInstance).set_data(Instance::new());
            send(&channel, "/server/recv", handle_status).await;
            return Ok(())
        }
    }
    Err(String::new())
}

pub async fn set_conn() {
    let config = config::init();
    let rabbitmq = config.get_rabbitmq();
    let connection = rabbitmq.get_connect().await;
    info!("正在设置Rabbit全局连接！");
    match RABBITMQ_CONN.set(Arc::new(Mutex::new(RabbitConnection {connection}))) {
        Ok(res) => {}
        Err(err) => {
            let connection = rabbitmq.get_connect().await;
            let mut lock = err.lock().await;
            lock.connection = connection;
        }
    }
    info!("设置Rabbit全局连接成功！");
}