package com.witdata.common.util;

import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.async.ResultCallback;
import com.github.dockerjava.api.command.*;
import com.github.dockerjava.api.model.Frame;
import com.github.dockerjava.api.model.StreamType;
import com.github.dockerjava.core.command.ExecStartResultCallback;

import java.io.*;
import java.util.concurrent.TimeUnit;

public class DockerUtils {
    private static DockerClient dockerClient;

    public static boolean pullImage(String imageName, String imageTag) {
        boolean result = false;
        try {
            result = dockerClient.pullImageCmd(imageName)
                    .start()
                    .awaitCompletion(30, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return result;
    }

    public static CreateContainerResponse createContainer(String imageName) {
        CreateContainerCmd createContainerCmd = dockerClient.createContainerCmd(imageName);
        createContainerCmd.withEnv("MYSQL_ALLOW_EMPTY_PASSWORD=yes");
        CreateContainerResponse response = createContainerCmd.exec();
        String id = response.getId();
        dockerClient.startContainerCmd(id).exec();
        ExecCreateCmdResponse cmdResponse = dockerClient.execCreateCmd(id)
                .withAttachStdin(true)
                .withAttachStdout(true)
                .withAttachStderr(true)
                .withCmd("bash")
                .withTty(true)
                .exec();
        StatsCmd statsCmd = dockerClient.statsCmd(id);
        System.out.println("statsCmd = " + statsCmd);
        ExecStartCmd execStartCmd = dockerClient.execStartCmd(cmdResponse.getId())
                .withExecId(response.getId())
                .withDetach(false)  // 不分离，保持交互模式
                .withTty(true);
        // 向容器的标准输入流发送数据
        String inputData = "mysql -u root";  // 输入数据，可以是任何 shell 命令或交互输入

        // 将输入数据转换为 InputStream
        InputStream stdin = new ByteArrayInputStream(inputData.getBytes());

        // 将 stdin 流传递给 ExecStartCmd
        execStartCmd.withStdIn(stdin);
        ResultCallback<Frame> startedExecCommand = execStartCmd.exec(new ResultCallback<Frame>() {
            @Override
            public void onStart(Closeable closeable) {
                System.out.println("Started exec command");
            }

            @Override
            public void onNext(Frame object) {
                // 输出容器中的标准输出或错误
                System.out.print(new String(object.getPayload()));
            }

            @Override
            public void onError(Throwable throwable) {
                System.out.println("throwable = " + throwable);
            }

            @Override
            public void onComplete() {

            }

            @Override
            public void close() throws IOException {

            }
        });

        dockerClient.stopContainerCmd(id).exec();
        System.out.println("1 =  1");
        dockerClient.removeContainerCmd(id);
        return response;
    }

    public static void setDockerClient(DockerClient dockerClient) {
        DockerUtils.dockerClient = dockerClient;
    }
}
