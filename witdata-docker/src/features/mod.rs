mod mqtt;
mod mysql;
mod log;
mod nacos;
mod grpc;
mod docker;

pub async fn init() {
    log::init();
    mysql::init().await;
    mqtt::init();
    // nacos::init().await;
    tokio::spawn(grpc::init());
}