use crate::features::docker::image::get_image_list;
use crate::features::grpc::display::send;
use crate::features::grpc::gen::docker::{ExecReply, ExecRequest};
use serde::Deserialize;
use serde_json::json;

#[derive(Deserialize)]
struct Image {
    pub name: String,
}

pub async fn image_list(data: ExecReply) {
    match get_image_list().await {
        Ok(res) => {
            let req = ExecRequest::ok(data.id, "/image/list", Some(json!({
                "value": res
            })));
            send(req).await;
        }
        Err(err) => {

        }
    }
}