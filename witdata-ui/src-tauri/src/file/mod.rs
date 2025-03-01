use futures_util::StreamExt;
use log::error;
use serde_json::json;
use tauri::{AppHandle, Emitter};
use tokio::fs::File;
use tokio::io::AsyncWriteExt;

#[tauri::command]
pub async fn download(app: AppHandle, url: String, path: String) {
    error!("url: {}, path: {}", url, path);
    match reqwest::get(url).await {
        Ok(res) => {
            let total = res.content_length().unwrap_or(0);
            let mut progress_total = 0;
            if let Ok(mut file) = File::create(path).await {
                let mut stream = res.bytes_stream();
                while let Some(Ok(item)) = stream.next().await {
                    match file.write_all(&item).await {
                        Ok(_) => {
                            let progress = item.len();
                            progress_total = progress + progress_total;
                            let _ = app.emit("/file/download", json!({
                                "progressTotal": progress_total,
                                "total": total,
                            }));
                        }
                        Err(_) => {}
                    }

                }
            }
        }
        Err(_) => {}
    }
}