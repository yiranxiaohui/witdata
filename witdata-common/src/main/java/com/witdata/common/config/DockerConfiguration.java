//package com.witdata.common.config;
//
//import com.github.dockerjava.api.DockerClient;
//import com.github.dockerjava.api.model.Info;
//import com.github.dockerjava.core.DefaultDockerClientConfig;
//import com.github.dockerjava.core.DockerClientBuilder;
//import com.github.dockerjava.core.DockerClientImpl;
//import com.github.dockerjava.httpclient5.ApacheDockerHttpClient;
//import com.github.dockerjava.transport.DockerHttpClient;
//import com.witdata.common.util.DockerUtils;
//import lombok.Data;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.net.URI;
//import java.time.Duration;
//
//@Configuration
//@ConfigurationProperties(prefix = "docker")
//@Data
//public class DockerConfiguration {
//
//    private String host;
//
//    @Bean
//    public DockerClient dockerClient() {
//        DefaultDockerClientConfig clientConfig = DefaultDockerClientConfig.createDefaultConfigBuilder()
//                .withDockerHost(host)
//                .withApiVersion("1.47")
//                .build();
//        // 创建DockerHttpClient
//        DockerHttpClient httpClient = new ApacheDockerHttpClient
//                .Builder()
//                .dockerHost(URI.create(host))
//                .maxConnections(100)
//                .connectionTimeout(Duration.ofSeconds(30))
//                .responseTimeout(Duration.ofSeconds(45))
//                .build();
//        DockerClient dockerClient = DockerClientImpl.getInstance(clientConfig, httpClient);
//        DockerUtils.setDockerClient(dockerClient);
//        return dockerClient;
//    }
//
//}
