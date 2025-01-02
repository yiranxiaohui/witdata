use bollard::image::ListImagesOptions;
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