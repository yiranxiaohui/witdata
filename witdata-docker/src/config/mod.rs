mod mysql;
mod grpc;

use std::fs;
use std::sync::LazyLock;
use serde::Deserialize;
use crate::config::grpc::Grpc;
use crate::config::mysql::Mysql;

#[derive(Deserialize, Debug)]
pub struct Axum {
    pub port: i32
}

#[derive(Deserialize, Debug, Clone)]
pub struct Mqtt {
    pub name: String,
    pub host: String,
    pub port: u16,
    pub username: String,
    pub password: String,
    pub topics: Vec<String>
}

#[derive(Deserialize, Debug)]
pub struct Config {
    pub axum: Axum,
    mqtt: Mqtt,
    mysql: Mysql,
    grpc: Grpc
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
}


pub fn init() -> Config {
    let content = fs::read_to_string("config.toml").expect("读取配置文件失败，请检查配置文件是否存在！");
    let config: Config = toml::from_str(content.as_str()).expect("读取配置文件失败，请检查配置文件格式是否符合要求！");
    config
}


pub static CONFIG: LazyLock<Config> = LazyLock::new(init);
