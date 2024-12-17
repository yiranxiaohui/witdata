mod docker;
mod router;
mod config;

use futures::StreamExt;
use std::ops::{Deref, DerefMut};
use tokio::io::AsyncWriteExt;
use crate::docker::ping;

#[tokio::main]
async fn main() {
    // router::init().await;
    // docker::init().await;
    ping().await;
}
