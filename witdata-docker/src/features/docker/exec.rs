use std::cell::OnceCell;
use std::collections::HashMap;
use std::error::Error;
use std::iter::Map;
use std::ops::Deref;
use std::pin::Pin;
use std::sync::{Arc, LazyLock};
use bollard::container::LogOutput;
use bollard::exec::{CreateExecOptions, CreateExecResults, StartExecOptions, StartExecResults};
use futures::{AsyncWrite, Stream, StreamExt, TryStreamExt};
use log::{error, info};
use tokio::sync::Mutex;
use tokio::io::AsyncWriteExt;
use crate::features::docker::get_docker;

pub struct DockerExec {
    pub session: HashMap<i64, Exec>
}

pub struct Exec {
    pub exec_results: CreateExecResults,
}

impl DockerExec {

    pub fn new() -> DockerExec{
        DockerExec {
            session: HashMap::new()
        }
    }

    pub async fn create_exec(id: i64, name: String) -> Result<String, String>{
        if let Ok(docker) = get_docker() {
            let create_config = CreateExecOptions {
                cmd: Some(vec!["bash"]),
                attach_stdin: Some(true),
                attach_stdout: Some(true),
                attach_stderr: Some(true),
                tty: Some(true),
                ..Default::default()
            };
            return match docker.create_exec(name.as_str(), create_config).await {
                Ok(res) => {
                    info!("create_exec.id = {}", id);
                    EXEC.clone().lock().await.session.insert(id, Exec {
                        exec_results: res,
                    });
                    info!("创建exec成功！");
                    Ok(String::new())
                }
                Err(err) => {
                    error!("创建Docker终端失败！");
                    error!("err = {:?}", err);
                    Err(String::new())
                }
            }
        }
        Err(String::new())
    }

    pub async fn run(&self, exec_id: i64, content: String) -> Result<String, String> {
        let exec = self.session.get(&exec_id);
        match exec {
            None => {
                error!("exec获取失败！");
            }
            Some(exec) => {
                let start_config = Some(StartExecOptions {
                    detach: false,
                    ..Default::default()
                });
                if let Ok(docker) = get_docker() {
                    info!("exec_id = {}", exec.exec_results.id);
                    if let Ok(results) = docker.start_exec(exec.exec_results.id.as_str(), start_config).await {
                        let (mut output, mut input) = match results {
                            StartExecResults::Attached { mut output, input } => (output, input),
                            StartExecResults::Detached => {
                                error!("启动Docker Exec终端失败！");
                                return Err(String::new());
                            }
                        };
                        match input.write(content.as_bytes()).await {
                            Ok(_ok) => {}
                            Err(err) => {
                                error!("写入命令失败！");
                                error!("error = {}", err);
                                return Err(String::new());
                            }
                        }
                        match input.flush().await {
                            Ok(_) => {}
                            Err(err) => {
                                error!("命令刷新失败！");
                                error!("error = {}", err);
                                return Err(String::new());
                            }
                        }
                        info!("count1 => {:?}", output.next().await);
                        info!("count2 => {:?}", output.next().await);
                        info!("count3 => {:?}", output.next().await);
                        info!("count4 => {:?}", output.next().await);
                    }
                }
            }
        }
        Ok(String::from("执行成功！"))
    }

    pub fn get_session() {

    }
}

pub static EXEC: LazyLock<Arc<Mutex<DockerExec>>> = LazyLock::new(|| {
    Arc::new(Mutex::new(DockerExec::new()))
});