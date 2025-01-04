package com.witdata.grpc;

import com.witdata.grpc.gen.docker.DockerImpl;
import io.grpc.Grpc;
import io.grpc.InsecureServerCredentials;
import io.grpc.Server;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.io.IOException;

@Slf4j
@Component
@RequiredArgsConstructor
@Data
public class GrpcServer {
    private Server server;
    private final DockerImpl docker;

    @PostConstruct
    public void start(Integer port) {
        try {
            server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
                    .addService(docker)
                    .build()
                    .start();
            log.info("Grpc server started, listening on {}", port);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}