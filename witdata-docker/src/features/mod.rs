pub mod mqtt;
mod mysql;
mod log;

pub async fn init() {
    log::init();
    mysql::init().await;
}