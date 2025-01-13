use std::sync::{Arc, OnceLock};
use std::thread::spawn;
use lapin::{Channel, Connection};
use log::{error, info};
use tokio::sync::Mutex;
use crate::features::rabbitmq::model::{Handle, HandleStatus};
use crate::features::rabbitmq::producer::instance::send;
use crate::features::rabbitmq::{consumer, RABBITMQ_CONN};
use crate::features::rabbitmq::producer::instance::INSTANCE_CHANNEL;
use crate::features::rabbitmq::subscribe;
pub static HEALTH_CHANNEL: OnceLock<Arc<Mutex<HealthChannel>>> = OnceLock::new();
#[derive(Debug)]
pub struct HealthChannel {
    pub channel: Channel
}
pub async fn init() {
    if let Ok(channel) = create_channel().await {
        match HEALTH_CHANNEL.get() {
            None => {
                HEALTH_CHANNEL.set(Arc::new(Mutex::new(HealthChannel {channel}))).expect("设置HEALTH_CHANNEL失败！");
            }
            Some(instance_channel) => {
                let mut lock = instance_channel.lock().await;
                lock.channel = channel;
            }
        }
    }
}

pub async fn create_channel() -> Result<Channel, String> {
    if let Some(conn) = RABBITMQ_CONN.get() {
        let conn = &conn.lock().await.connection;
        match conn.create_channel().await {
            Ok(channel) => {
                channel.on_error(|e| {
                    spawn(on_error);
                });
                info!("Health初始化成功！");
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

pub async fn on_error() {
    if let Some(channel) = HEALTH_CHANNEL.get() {
        let channel = &channel.lock().await.channel;
        channel.close(0, "reply").await.expect("TODO: panic message");
    }
}

