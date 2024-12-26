use std::{thread::sleep, time::Duration};

use crate::features::mqtt;
mod docker;
mod router;
mod config;
mod features;
mod model;

#[tokio::main]
async fn main() {
    features::init().await;
    mqtt::init();
    // router::init().await;
    // docker::init().await;
    // ping().await;
    loop {}
}
