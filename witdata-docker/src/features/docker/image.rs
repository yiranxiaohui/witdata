use bollard::image::{CreateImageOptions, ListImagesOptions};
use bollard::models::ImageSummary;
use log::error;
use crate::features::docker::get_docker;

pub async fn get_image_list() -> Result<Vec<ImageSummary>, String> {
    if let Ok(docker) = get_docker() {
        return match docker.list_images(None::<ListImagesOptions<String>>).await {
            Ok(res) => {
                Ok(res)
            }
            Err(err) => {
                error!("停止容器失败！");
                error!("error = {:?}", err);
                Err(String::new())
            }
        };
    }
    Err(String::new())
}

pub async fn pull_image(image_name: String) {
    if let Ok(docker) = get_docker() {
        let options = Some(CreateImageOptions {
            from_image: image_name.as_str(),
            ..Default::default()
        });
        let _ = docker.create_image(options, None, None);
    }
}