use std::time::Duration;
use log::{error, info};
use tokio::time::sleep;
use tonic::{Response, Status};
use tonic::transport::Channel;
use crate::features;
use crate::features::grpc::gen::docker::docker_client::DockerClient;
use crate::features::grpc::gen::docker::{HealthCheckRequest, HealthCheckResponse};
use crate::features::grpc::gen::docker::health_check_response::ServingStatus;

impl HealthCheckRequest {
    pub fn ok() -> HealthCheckRequest {
        HealthCheckRequest {
            service: "docker".to_string(),
        }
    }
}

pub async fn init(mut client: DockerClient<Channel>) {
    loop {
        match client.check(HealthCheckRequest::ok()).await {
            Ok(res) => {
                match res.get_ref().status() {
                    ServingStatus::Unknown => {}
                    ServingStatus::Serving => {
                        info!("服务心跳检查成功！");
                    }
                    ServingStatus::NotServing => {}
                    ServingStatus::ServiceUnknown => {}
                }
            }
            Err(err) => {
                error!("error = {:?}", err);
            }
        };
        sleep(Duration::from_secs(15)).await;
    }
}