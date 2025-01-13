use log::info;
use crate::config::edit_instance_id;
use crate::features::rabbitmq::model::HandleStatus;
use crate::model::instance::Instance;

pub async fn display_register_instance(handle_status: HandleStatus) {
    if let Some(data) = handle_status.data {
        info!("data => {}", data);
        if let Ok(data) = data.parse() {
            edit_instance_id(data);
        }
    }
}