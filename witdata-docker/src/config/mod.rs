mod mysql;
mod grpc;
mod rabbitmq;

use std::fs;
use std::sync::{Arc, LazyLock};
use serde::{Deserialize, Serialize};
use tokio::sync::Mutex;
use crate::config::grpc::Grpc;
use crate::config::mysql::Mysql;
use crate::config::rabbitmq::RabbitMQ;

#[derive(Deserialize, Debug, Serialize)]
pub struct Axum {
    pub port: i32
}

#[derive(Deserialize, Debug, Clone, Serialize)]
pub struct Mqtt {
    pub name: String,
    pub host: String,
    pub port: u16,
    pub username: String,
    pub password: String,
    pub topics: Vec<String>
}

#[derive(Deserialize, Debug, Serialize)]
pub struct Config {
    pub instance_id: i64,
    pub axum: Axum,
    mqtt: Mqtt,
    mysql: Mysql,
    grpc: Grpc,
    rabbitmq: RabbitMQ
}

impl Config {
    pub fn get_mqtt(&self) -> Mqtt {
        self.mqtt.clone()
    }

    pub fn get_mysql(&self) -> Mysql {
        self.mysql.clone()
    }

    pub fn get_grpc(&self) -> Grpc {
        self.grpc.clone()
    }

    pub fn get_rabbitmq(&self) -> RabbitMQ {
        self.rabbitmq.clone()
    }
}


pub fn init() -> Config {
    let content = fs::read_to_string("config.toml").expect("读取配置文件失败，请检查配置文件是否存在！");
    let config: Config = toml::from_str(content.as_str()).expect("读取配置文件失败，请检查配置文件格式是否符合要求！");
    config
}

pub fn edit_instance_id(instance_id: i64) {
    let mut config = init();
    config.grpc.instance_id = Some(instance_id);
    let toml = toml::to_string(&config).expect("转换TOML失败！");
    fs::write("config.toml", toml).expect("刷新配置文件失败！");
}


pub static CONFIG: LazyLock<Arc<Mutex<Config>>> = LazyLock::new(|| {
    Arc::new(Mutex::new(init()))
});
