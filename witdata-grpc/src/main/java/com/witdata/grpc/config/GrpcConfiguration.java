package com.witdata.grpc.config;

import com.witdata.grpc.GrpcServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@Slf4j
public class GrpcConfiguration {
    @Value("${grpc.port}")
    private Integer port;

    @Bean
    public GrpcServer grpcServer() {
        log.info("grpcServer started at port {}", port);
        final GrpcServer grpcServer = new GrpcServer();
        grpcServer.start(port);
        return grpcServer;
    }


}
