mod exec;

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

pub async fn create_container(image: String, name: String) -> Result<ContainerCreateResponse, String> {
    if let Ok(docker) = get_docker() {
        let options = Some(CreateContainerOptions {
            name,
            ..Default::default()
        });
        let config = Config {
            image: Some(image),
            env: Some(vec!["MYSQL_ALLOW_EMPTY_PASSWORD=yes".to_string()]),
            ..Default::default()
        };
        return match docker.create_container(options, config).await {
            Ok(res) => {
                info!("{:?}", res);
                Ok(res)
            }
            Err(err) => {
                error!("创建容器失败！");
                error!("error = {:?}", err);
                Err(String::new())
            }
        }
    }
    Err(String::new())
}

pub async fn start_container(name: String) -> Result<(), String> {
    if let Ok(docker) = get_docker() {
        return match docker.start_container(name.as_str(), None::<StartContainerOptions<String>>).await {
            Ok(_res) => {
                Ok(())
            }
            Err(err) => {
                error!("启动容器失败！");
                error!("error = {:?}", err);
                Err(String::new())
            }
        };
    }
    Err(String::new())
}

pub async fn stop_container(name: String) -> Result<(), String> {
    if let Ok(docker) = get_docker() {
        return match docker.stop_container(name.as_str(), None::<StopContainerOptions>).await {
            Err(err) => {
                error!("停止容器失败！");
                error!("error = {:?}", err);
                Err(String::new())
            }
            _ => {
                Ok(())
            }
        };
    }
    Err(String::new())
}

pub async fn remove_container(name: String) -> Result<(), String> {
    if let Ok(docker) = get_docker() {
        return match docker.remove_container(name.as_str(), None::<RemoveContainerOptions>).await {
            Err(err) => {
                error!("删除容器失败！");
                error!("error = {:?}", err);
                Err(String::new())
            }
            _ => {
                Ok(())
            }
        };
    }
    Err(String::new())
}

pub async fn exec(command: String) {
    if let Ok(dockerExec) = DockerExec::new("".to_string()).await {
        dockerExec.run(command).await.expect("TODO: panic message");
    }
}