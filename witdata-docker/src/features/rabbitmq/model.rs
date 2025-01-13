use std::str::FromStr;
use serde::{Deserialize, Serialize};

#[derive(Deserialize, Debug, Serialize)]
pub struct HandleStatus {
    pub id: i64,
    pub handle: Handle,
    pub data: Option<String>,
}

#[derive(Debug, Deserialize, Serialize)]
pub enum Handle {
    GetContainerList,
    CreateContainer,
    StartContainer,
    StopContainer,
    RemoveContainer,
    GetImageList,
    RemoveImage,
    PullImage,
    RegisterInstance,
    CheckInstance,
    GetConfig,
    Other
}

impl HandleStatus {
    pub fn new(id: i64, handle: Handle) -> Self {
        HandleStatus {
            id,
            handle,
            data: None
        }
    }

    pub fn set_data <T: Serialize>(mut self, data: T) -> HandleStatus {
        if let Ok(data) = serde_json::to_string(&data) {
            self.data = Some(data);
        }
        self
    }
}

impl FromStr for Handle {
    type Err = String;

    fn from_str(s: &str) -> Result<Self, Self::Err> {
        match s {
            "/create/container" => {
                Ok(Handle::CreateContainer)
            }
            _ => {
                Ok(Handle::Other)
            }
        }
    }
}

