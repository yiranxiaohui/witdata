use std::fs;
use std::sync::LazyLock;
use serde::Deserialize;

#[derive(Deserialize, Debug)]
pub struct Axum {
    pub port: i32
}

#[derive(Deserialize, Debug)]
pub struct Config {
    pub axum: Axum
}

pub fn init() -> Config {
    let content = fs::read_to_string("config.toml").expect("读取配置文件失败，请检查配置文件是否存在！");
    let config: Config = toml::from_str(content.as_str()).expect("读取配置文件失败，请检查配置文件格式是否符合要求！");
    config
}

pub static CONFIG: LazyLock<Config> = LazyLock::new(init);
