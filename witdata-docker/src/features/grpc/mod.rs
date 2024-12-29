use futures::{FutureExt, SinkExt, StreamExt};
use std::sync::OnceLock;
use std::time::Duration;
use log::{error, info};
use tokio::spawn;
use tokio::sync::mpsc;
use tokio::sync::mpsc::error::SendError;
use tokio_stream::wrappers::ReceiverStream;
use tonic::transport::Channel;
use tonic::{IntoRequest, IntoStreamingRequest, Request, Streaming};
use crate::features::grpc::gen::docker::docker_client::DockerClient;
use crate::features::grpc::gen::docker::ExecRequest;

mod gen;

pub static CLIENT: OnceLock<DockerClient<Channel>> = OnceLock::new();

pub async fn init() {
    let mut client = DockerClient::connect("http://localhost:12890").await.unwrap();
    let (tx, rx) = mpsc::channel(10000);
    let req_stream = ReceiverStream::new(rx);
    spawn(async move {
        loop {
            let request = ExecRequest {
                r#type: "hello".to_string(),
                status: "".to_string(),
            };
            match tx.send(request).await {
                Ok(_) => {
                    info!("Successfully executed");
                }
                Err(err) => {
                    error!("{}", err);
                }
            };
            tokio::time::sleep(Duration::from_secs(1)).await;
        }
    });
    spawn(async move {
        info!("Starting runtime");
        tokio::time::sleep(Duration::from_secs(5)).await;
    });
    if let Ok(response) = client.exec(Request::new(req_stream)).await {
        info!("response = {:?}", response);
        spawn(async move {
            let mut res_stream = response.into_inner();
            while let Some(item) = res_stream.next().await {
                info!("received: {}", item.unwrap().message);
            }
            info!("received: {:?}", res_stream);
        });
    }
    CLIENT.get_or_init(|| client.clone());
}