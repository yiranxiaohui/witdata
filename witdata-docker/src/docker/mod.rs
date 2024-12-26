// use bollard::container::{Config, CreateContainerOptions, RemoveContainerOptions, StartContainerOptions};
// use bollard::exec::{CreateExecOptions, StartExecOptions, StartExecResults};
// use bollard::Docker;
// use futures::StreamExt;
// use std::io;
// use std::io::Write;
// use std::time::Duration;
// use tokio::io::AsyncWriteExt;
//
// fn get_docker() -> Docker {
//     Docker::connect_with_local_defaults().unwrap()
//     // Docker::connect_with_socket_defaults().unwrap()
// }
//
// pub async fn ping() {
//     let docker = get_docker();
//     let message = docker.ping().await.unwrap();
//     println!("{}", message);
// }
//
// pub async fn create_container() {
//     let docker = get_docker();
//     let options = Some(CreateContainerOptions{
//         ..Default::default()
//     });
//     let config = Config {
//         image: Some("registry.cn-hangzhou.aliyuncs.com/witdata/mysql:8.4.3"),
//         env: Some(vec!["MYSQL_ALLOW_EMPTY_PASSWORD=yes"]),
//         ..Default::default()
//     };
//     let res = docker.create_container(options, config).await.expect("创建成功！");
//     println!("{:?}", res);
// }
//
// pub async fn init() {
//     let id = res.id.as_str();
//     docker.start_container(id, None::<StartContainerOptions<String>>).await.expect("启动失败！");
//     tokio::time::sleep(Duration::from_secs(2)).await;
//     let config = CreateExecOptions {
//         cmd: Some(vec!["bash"]),
//         attach_stdin: Some(true),
//         attach_stdout: Some(true),
//         attach_stderr: Some(true),
//         tty: Some(true),
//         ..Default::default()
//     };
//     let exec = docker.create_exec(id, config).await.expect("创建失败！");
//     let config = Some(StartExecOptions {
//         detach: false,
//         ..Default::default()
//     });
//     let results = docker.start_exec(exec.id.as_str(), config).await.unwrap();
//     // 处理执行输出
//     let (mut output, mut input) = match results {
//         StartExecResults::Attached { mut output, input, .. } => (output, input),
//         StartExecResults::Detached => {
//             return;
//         }
//     };
//
//     // 读取容器输出并显示
//     tokio::spawn(async move {
//         while let Some(line) = output.next().await {
//             match line {
//                 Ok(output_line) => {
//                     print!("{}", output_line);
//                 }
//                 Err(e) => {
//                     eprintln!("Error reading output: {}", e);
//                     break;
//                 }
//             }
//         }
//     });
//
//     // 向容器发送输入命令
//     let mut stdin = io::stdin();
//     loop {
//         // 读取用户输入
//         let mut command = String::new();
//         io::stdout().flush().unwrap();
//         stdin.read_line(&mut command).expect("TODO: panic message");
//
//         let command = command.replace("\r", "");
//         // 如果用户输入了 "exit" 就退出
//         if command.trim() == "exit" {
//             break;
//         }
//
//         // 将命令写入容器的标准输入
//         input.write(command.as_bytes()).await.unwrap();
//         input.flush().await.unwrap();
//     }
//     docker.remove_container(id, Some(RemoveContainerOptions {
//         force: true,
//         ..Default::default()
//     })).await.expect("删除失败！");
// }