pub mod exec;
pub mod image;
pub mod container;
pub mod execute;

use std::future::Future;
use bollard::container::{Config, CreateContainerOptions, RemoveContainerOptions, StartContainerOptions, StopContainerOptions};
use bollard::exec::{CreateExecOptions, StartExecOptions, StartExecResults};
use bollard::Docker;
use futures::StreamExt;
use std::io;
use std::io::Write;
use std::time::Duration;
use bollard::errors::Error;
use bollard::models::ContainerCreateResponse;
use log::{error, info};
use tokio::io::AsyncWriteExt;
use uuid::uuid;
use crate::features::docker::exec::DockerExec;

fn get_docker() -> Result<Docker, String> {
    match Docker::connect_with_local_defaults() {
        Ok(client) => {
            Ok(client)
        }
        Err(err) => {
            error!("连接Docker实例失败！");
            error!("{:?}", err);
            Err(String::new())
        }
    }
}

pub async fn ping() {
    if let Ok(docker) = get_docker() {
        let message = docker.ping().await.unwrap();
        println!("{}", message);
    }
}



pub async fn exec(command: String) {
    // if let Ok(dockerExec) = DockerExec::new("".to_string()).await {
    //     dockerExec.run(command).await.expect("TODO: panic message");
    // }
}