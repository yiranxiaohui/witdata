use bollard::container::{Config, CreateContainerOptions, RemoveContainerOptions, StartContainerOptions, StopContainerOptions};
use bollard::models::ContainerCreateResponse;
use log::{error, info};
use crate::features::docker::get_docker;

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
            Ok(_) => {
                info!("停止容器成功！");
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
            Ok(_) => {
                info!("删除容器{}成功！", name);
                Ok(())
            }
        };
    }
    Err(String::new())
}