use serde::Deserialize;

#[derive(Debug, Deserialize, Clone)]
pub struct Grpc {
    pub instance_id: Option<i64>,
    pub url: String,
}