mod consumer;
mod model;
mod display;
mod producer;
use std::future::Future;
use std::pin::Pin;
use std::sync::OnceLock;
use std::time::Duration;
use futures::future::err;
use lapin::{Channel, Connection, Consumer, ConsumerDelegate, Queue};
use lapin::message::DeliveryResult;
use lapin::options::{BasicAckOptions, BasicConsumeOptions, QueueDeclareOptions};
use lapin::types::FieldTable;
use log::{error, info};
use tokio::time::sleep;
use crate::config;
use crate::features::rabbitmq::producer::instance;

pub static RABBITMQ_CONN: OnceLock<Connection> = OnceLock::new();

pub async fn init() {
    let config = config::init();
    let instance_id = config.instance_id;
    let rabbitmq = config.get_rabbitmq();
    let conn = rabbitmq.get_connect().await;
    instance::init(&conn).await;
    let channel = conn.create_channel().await.expect("创建channel失败！");
    subscribe(&channel, instance_id).await;
    sleep(Duration::from_secs(1)).await;
    RABBITMQ_CONN.set(conn).expect("RabbitMQ连接持久化失败！");
    tokio::signal::ctrl_c().await.expect("Failed to listen for ctrl_c");
}

pub async fn subscribe(channel: &Channel, instance_id: i64) {
    let queue_name = format!("/instance/{}", instance_id);
    if let Ok(res) = create_queue(&channel, queue_name.clone()).await {
        if let Ok(consumer) = channel.basic_consume(queue_name.as_str(), "",
                                                    BasicConsumeOptions::default(),
                                                    FieldTable::default()).await {
            consumer.set_delegate(consumer::InstanceConsumer);
            info!("订阅{}成功！", queue_name);
        } else {
            error!("订阅{}失败！", queue_name);
        }
    }
}

pub async fn create_queue(channel: &Channel, queue_name: String) -> Result<Queue, String> {
    match channel.queue_declare(queue_name.as_str(),
                          QueueDeclareOptions::default(),
                          FieldTable::default()
    ).await {
        Ok(ok) => {
            Ok(ok)
        }
        Err(err) => {
            error!("声明队列{}失败！", queue_name);
            Err(String::new())
        }
    }
}