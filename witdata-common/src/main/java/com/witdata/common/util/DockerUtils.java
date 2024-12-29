//package com.witdata.common.util;
//
//import com.github.dockerjava.api.DockerClient;
//import com.github.dockerjava.api.async.ResultCallback;
//import com.github.dockerjava.api.async.ResultCallbackTemplate;
//import com.github.dockerjava.api.command.*;
//import com.github.dockerjava.api.model.Frame;
//import com.github.dockerjava.api.model.StreamType;
//import com.github.dockerjava.core.command.ExecStartResultCallback;
//
//import java.io.*;
//import java.util.concurrent.TimeUnit;
//
//public class DockerUtils {
//    private static DockerClient dockerClient;
//
//    public static boolean pullImage(String imageName, String imageTag) {
//        boolean result = false;
//        try {
//            result = dockerClient.pullImageCmd(imageName)
//                    .start()
//                    .awaitCompletion(30, TimeUnit.SECONDS);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        return result;
//    }
//
//    public static CreateContainerResponse createContainer(String imageName) {
//        CreateContainerCmd createContainerCmd = dockerClient.createContainerCmd(imageName);
//        createContainerCmd.withEnv("MYSQL_ALLOW_EMPTY_PASSWORD=yes");
//        CreateContainerResponse response = createContainerCmd.exec();
//        String id = response.getId();
//        dockerClient.startContainerCmd(id).exec();
//        ExecCreateCmdResponse cmdResponse = dockerClient.execCreateCmd(id)
//                .withAttachStdin(true)
//                .withAttachStdout(true)
//                .withAttachStderr(true)
//                .withCmd("bash")
//                .withTty(true)
//                .exec();
//        StatsCmd statsCmd = dockerClient.statsCmd(id);
//        System.out.println("statsCmd = " + statsCmd);
//        ExecStartCmd execStartCmd = dockerClient.execStartCmd(cmdResponse.getId())
//                .withExecId(response.getId())
//                .withDetach(false)  // 不分离，保持交互模式
//                .withTty(true);
//        execStartCmd.exec(new ResultCallbackTemplate<>() {
//            @Override
//            public void onNext(Frame object) {
//
//            }
//        });
//        dockerClient.stopContainerCmd(id).exec();
//        System.out.println("1 =  1");
//        dockerClient.removeContainerCmd(id);
//        return response;
//    }
//
//    public static void setDockerClient(DockerClient dockerClient) {
//        DockerUtils.dockerClient = dockerClient;
//    }
//}
