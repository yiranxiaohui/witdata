use std::thread::spawn;
use std::time::Duration;
use log::info;
use tokio::signal;
use tokio::time::sleep;

mod router;
mod config;
mod features;
mod model;

#[tokio::main(flavor = "multi_thread", worker_threads = 10)]
async fn main() {
    tokio::spawn(features::init());
    // 等待 Ctrl+C 信号
    println!("Press Ctrl+C to stop.");
    // spawn(|| {
    //     loop {
    //         info!("Starting runtime");
    //     }
    // });
    signal::ctrl_c().await.expect("Failed to listen for Ctrl+C");

    println!("Received Ctrl+C, stopping the main thread.");
}
