mod docker;

use log::error;
use crate::features::grpc::display::docker::{display_create, display_remove, display_start, display_stop};
use crate::features::grpc::gen::docker::{ExecReply, ExecRequest};
use serde::Deserialize;
use serde_json::json;
use crate::features::grpc::SENDER;

pub async fn display(data: ExecReply) {
    if data.r#type.starts_with("create") {
        display_create(data).await;
    } else if data.r#type.starts_with("start") {
        display_start(data).await;
    } else if data.r#type.starts_with("stop") {
        display_stop(data).await;
    } else if data.r#type.starts_with("remove") {
        display_remove(data).await;
    }
}

pub async fn send(data: ExecRequest) {
    if let Some(tx) = SENDER.get() {
        let sender = tx.lock().await;
        match sender.send(data).await {
            Ok(_) => {}
            Err(err) => {
                error!("发送消息失败！");
                error!("err => {:?}", err);
            }
        }
    }
}