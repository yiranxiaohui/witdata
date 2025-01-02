use log::{error, info};
use serde::Deserialize;
use serde_json::{json, Value};
use crate::features::docker::container::{create_container, remove_container, start_container, stop_container};
use crate::features::grpc::display::send;
use crate::features::grpc::gen::docker::{ExecReply, ExecRequest};
use crate::features::grpc::SENDER;

#[derive(Deserialize)]
struct Container {
    pub id: Option<String>,
    pub image: Option<String>,
    pub name: Option<String>,
}

pub async fn display_create(data: ExecReply) {
    let create: Container = serde_json::from_str(data.status.as_str()).unwrap();
    let res = create_container(create.image.unwrap(), create.name.unwrap()).await.unwrap();
    let req = ExecRequest::ok(data.id, "/container/create", Some(json!({
        "id": res.id
    })));
    send(req).await;
}

pub async fn display_start(data: ExecReply) {
    let start: Container = serde_json::from_str(data.status.as_str()).unwrap();
    info!("start => {:?}", start.name);
    match start_container(start.name.unwrap()).await {
        Ok(_) => {
            let req = ExecRequest::ok(data.id, "/container/start", None);
            send(req).await;
        }
        Err(_) => {}
    }
}

pub async fn display_stop(data: ExecReply) {
    let start: Container = serde_json::from_str(data.status.as_str()).unwrap();
    info!("stop => {:?}", start.name);
    match stop_container(start.name.unwrap()).await {
        Ok(_) => {
            let req = ExecRequest::ok(data.id, "/container/stop", None);
            send(req).await;
        }
        Err(_) => {}
    }
}

pub async fn display_remove(data: ExecReply) {
    let start: Container = serde_json::from_str(data.status.as_str()).unwrap();
    info!("remove => {:?}", start.name);
    match remove_container(start.name.unwrap()).await {
        Ok(_) => {
            let req = ExecRequest::ok(data.id, "/container/remove", None);
            send(req).await;
        }
        Err(_) => {}
    }
}