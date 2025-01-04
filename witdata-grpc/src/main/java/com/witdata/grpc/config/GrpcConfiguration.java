package com.witdata.grpc.config;

import com.witdata.grpc.GrpcServer;
import com.witdata.grpc.gen.docker.DockerImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class GrpcConfiguration {
    @Value("${grpc.port}")
    private Integer port;

    @Bean
    public GrpcServer grpcServer(DockerImpl docker) {
        GrpcServer grpcServer = new GrpcServer(docker);
        grpcServer.start(port);
        return grpcServer;
    }
}
