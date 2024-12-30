use log::error;
use serde::Deserialize;
use serde_json::json;
use tokio::sync::mpsc::error::SendError;
use crate::features::docker::create_container;
use crate::features::grpc::gen::docker::{ExecReply, ExecRequest};
use crate::features::grpc::SENDER;

#[derive(Deserialize)]
struct CreateContainer {
    pub image: String,
    pub name: String,
}

pub async fn display(data: ExecReply) {
    if data.r#type.starts_with("create") {
        display_create(data).await;
    }
}

pub async fn display_create(data: ExecReply) {
    let create: CreateContainer = serde_json::from_str(data.status.as_str()).unwrap();
    let res = create_container(create.image, create.name).await.unwrap();
    if let Some(tx) = SENDER.get() {
        let sender = tx.lock().await;
        let req = ExecRequest {
            r#type: "create".to_string(),
            status: json!({
                    "id": res.id
                }).to_string(),
        };
        match sender.send(req).await {
            Ok(_) => {}
            Err(err) => {
                error!("发送消息失败！", err);
            }
        }
    }
}