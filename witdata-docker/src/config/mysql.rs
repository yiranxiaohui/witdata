use serde::Deserialize;

#[derive(Deserialize, Debug, Clone)]
pub struct Mysql {
    pub host: String,
    pub port: u16,
    pub username: String,
    pub password: String,
    pub database: String,
}