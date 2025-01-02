use log::{error, info};
use crate::features::docker::exec::EXEC;

pub async fn start_execute(id: i64, command: String) {
    match EXEC.clone().lock().await.run(id, command).await {
        Ok(ok) => {
            info!("ok = {}", ok);
        }
        Err(err) => {
            error!("error = {}", err);
        }
    };
    // if let Some(exec) = exec {
    //     let exec_id = exec.exec_results.id.clone();
    //     if let Ok(docker) = get_docker() {
    //         if let Ok(StartExecResults::Attached { mut output, mut input }) =  docker.start_exec(exec_id.as_str(), None).await {
    //             match input.write(command.as_bytes()).await {
    //                 Ok(_ok) => {}
    //                 Err(err) => {
    //                     error!("写入命令失败！");
    //                     error!("error = {}", err);
    //                 }
    //             }
    //             match input.flush().await {
    //                 Ok(_) => {}
    //                 Err(err) => {
    //                     error!("命令刷新失败！");
    //                     error!("error = {}", err);
    //                 }
    //             }
    //             info!("count => {:?}", output.next().await);
    //         }
    //     }
    // }
}