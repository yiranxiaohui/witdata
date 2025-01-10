use lapin::{Connection, ConnectionProperties};
use log::info;
use serde::{Deserialize, Serialize};

#[derive(Deserialize, Debug, Serialize, Clone)]
pub struct RabbitMQ {
    pub addr: String
}

impl RabbitMQ {
    pub async fn get_connect(&self) -> Connection{
        let conn = Connection::connect(self.addr.as_str(), ConnectionProperties::default())
            .await.expect("连接RabbitMQ失败！");
        info!("Connected to RabbitMQ!");
        return conn;
    }
}
