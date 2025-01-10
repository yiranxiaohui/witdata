use std::sync::{LazyLock, OnceLock};
use tokio::runtime::Runtime;
use tokio::{runtime, signal};

mod router;
mod config;
mod features;
mod model;

pub static RUNTIME:LazyLock<Runtime> = LazyLock::new(|| {
    Runtime::new().unwrap()
});

fn main() {
    RUNTIME.block_on(features::init());
}
