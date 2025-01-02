use serde::Deserialize;
use serde_json::json;
use crate::features::docker::exec::{DockerExec, EXEC};
use crate::features::docker::execute::start_execute;
use crate::features::grpc::display::send;
use crate::features::grpc::gen::docker::{ExecReply, ExecRequest};

#[derive(Deserialize)]
struct Execute {
    name: String,
    command: Option<String>
}

pub async fn display_create_execute(data: ExecReply) {
    let execute: Execute = serde_json::from_str(data.status.as_str()).unwrap();
    match DockerExec::create_exec(data.id, execute.name).await {
        Ok(_) => {}
        Err(_) => {}
    };
    let req = ExecRequest::ok(data.id, "/execute/create", None);
    send(req).await;
}

pub async fn display_start_execute(data: ExecReply) {
    let execute: Execute = serde_json::from_str(data.status.as_str()).unwrap();
    start_execute(data.id, execute.name).await;
    let req = ExecRequest::ok(data.id, "/execute/start", None);
    send(req).await;
}