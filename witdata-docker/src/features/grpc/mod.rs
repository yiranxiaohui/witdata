use futures::{FutureExt, SinkExt, StreamExt};
use std::sync::{Arc, OnceLock};
use std::time::Duration;
use log::{error, info};
use serde_json::{json, Value};
use tokio::spawn;
use tokio::sync::{mpsc, Mutex};
use tokio::sync::mpsc::error::SendError;
use tokio::sync::mpsc::Sender;
use tokio::time::sleep;
use tokio_stream::wrappers::ReceiverStream;
use tonic::transport::{Channel, Error};
use tonic::{IntoRequest, IntoStreamingRequest, Request, Streaming};
use crate::config::CONFIG;
use crate::features::grpc::display::display;
use crate::features::grpc::gen::docker::docker_client::DockerClient;
use crate::features::grpc::gen::docker::ExecRequest;

mod gen;
mod display;
mod check;

pub static CLIENT: OnceLock<DockerClient<Channel>> = OnceLock::new();
pub static SENDER: OnceLock<Arc<Mutex<Sender<ExecRequest>>>> = OnceLock::new();

impl ExecRequest {
    pub fn ok(id: i64, r#type: &str, status: Option<Value>) -> ExecRequest{
        ExecRequest {
            id,
            code: 200,
            msg: "".to_string(),
            r#type: r#type.to_string(),
            status: status.unwrap_or(json!({})).to_string(),
        }
    }
}

pub async fn get_client() -> DockerClient<Channel> {
    loop {
        let grpc = CONFIG.get_grpc();
        match  DockerClient::connect(grpc.url).await {
            Ok(client) => {
                info!("Grpc初始化成功！");
                return client;
            }
            Err(err) => {
                error!("error = {}", err.to_string());
            }
        }
        sleep(Duration::from_secs(1)).await;
    }
}

pub async fn init() {
    let mut client = get_client().await;
    let (tx, rx) = mpsc::channel(1000);
    let req_stream = ReceiverStream::new(rx);
    tx.send(ExecRequest::ok(0, "hello", None)).await.unwrap();
    spawn(check::init(client.clone()));
    if let Ok(response) = client.exec(Request::new(req_stream)).await {
        info!("response = {:?}", response);
        spawn(async move {
            let mut res_stream = response.into_inner();
            while let Some(item) = res_stream.next().await {
                if let Ok(reply) = item {
                    spawn(display(reply));
                }
            }
        });
    }
    set_sender(Arc::new(Mutex::new(tx))).await;
    set_client(client).await;
}

pub async fn set_sender(tx: Arc<Mutex<Sender<ExecRequest>>>) {
    match SENDER.set(tx) {
        Ok(_) => {}
        Err(err) => {
            sleep(Duration::from_secs(5)).await;
        }
    }
}

pub async fn set_client(client: DockerClient<Channel>) {
    match CLIENT.set(client.clone()) {
        Ok(_) => {}
        Err(err) => {
            sleep(Duration::from_secs(5)).await;
        }
    }
}