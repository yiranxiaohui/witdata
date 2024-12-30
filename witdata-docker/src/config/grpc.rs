use serde::Deserialize;

#[derive(Debug, Deserialize, Clone)]
pub struct Grpc {
    pub url: String,
}