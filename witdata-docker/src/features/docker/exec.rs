use std::error::Error;
use std::pin::Pin;
use bollard::container::LogOutput;
use bollard::exec::{CreateExecOptions, StartExecOptions, StartExecResults};
use futures::{AsyncWrite, AsyncWriteExt, Stream};
use log::error;
use crate::features::docker::get_docker;

pub struct DockerExec {
    pub output: Pin<Box<dyn Stream<Item = Result<LogOutput, bollard::errors::Error>> + Send>>,
    pub input: Pin<Box<dyn tokio::io::AsyncWrite + Send>>,
}

impl DockerExec {

    pub async fn new(id: String) -> Result<DockerExec, String> {
        if let Ok(docker) = get_docker() {
            let create_config = CreateExecOptions {
                cmd: Some(vec!["bash"]),
                attach_stdin: Some(true),
                attach_stdout: Some(true),
                attach_stderr: Some(true),
                tty: Some(true),
                ..Default::default()
            };
            if let Ok(create) = docker.create_exec(id.as_str(), create_config).await {
                let start_config = Some(StartExecOptions {
                    detach: false,
                    ..Default::default()
                });
                if let Ok(results) = docker.start_exec(create.id.as_str(), start_config).await {
                    let (mut output, mut input) = match results {
                        StartExecResults::Attached { mut output, input } => (output, input),
                        StartExecResults::Detached => {
                            error!("启动Docker Exec终端失败！");
                            return Err(String::new());
                        }
                    };
                    return Ok(DockerExec {
                        output,
                        input
                    });
                }
            }
        }
        Err(String::new())
    }

    pub async fn run(mut self, command: String) -> Result<String, String> {
        // // 将命令写入容器的标准输入
        // match self.input.write(command.as_bytes()).await {
        //     Ok(_ok) => {}
        //     Err(err) => {
        //         error!("写入命令失败！");
        //         error!("error = {}", err);
        //         return Err(String::new());
        //     }
        // };
        // match self.input.flush().await {
        //     Ok(_) => {}
        //     Err(err) => {
        //         error!("命令刷新失败！");
        //         error!("error = {}", err);
        //         return Err(String::new());
        //     }
        // };
        Ok(String::from("执行成功！"))
    }
}