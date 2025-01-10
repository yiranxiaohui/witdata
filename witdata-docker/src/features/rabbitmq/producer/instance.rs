use std::future::Future;
use std::sync::OnceLock;
use lapin::{BasicProperties, Channel, Connection};
use lapin::options::BasicPublishOptions;
use log::error;
use crate::features::rabbitmq::model::{Handle, HandleStatus};

pub static INSTANCE_CHANNEL: OnceLock<Channel> = OnceLock::new();

pub async fn init(conn: &Connection) {
    match conn.create_channel().await {
        Ok(ok) => {
            let _ = INSTANCE_CHANNEL.set(ok);
        }
        Err(err) => {
            error!("为Instance创建Channel失败!");
        }
    };
}

pub async fn get_instance() {
}

pub async fn send(queue_name: &str, handle_status: HandleStatus) {
    if let Some(channel) = INSTANCE_CHANNEL.get() {
        if let Ok(data) = serde_json::to_string(&handle_status) {
            match channel.basic_publish("",
                                  queue_name,
                                  BasicPublishOptions::default(),
                                  data.as_bytes(),
                                  BasicProperties::default()
            ).await {
                Ok(_) => {}
                Err(err) => {
                    error!("发送ID = {}的消息失败！", handle_status.id);
                    error!("error = {}", err);
                }
            }
        }
    }
}

pub async fn send_status() {
    let mut handle = HandleStatus::new(0, Handle::CheckInstance);
    // handle.set_data();
    // send("/server/recv");
}