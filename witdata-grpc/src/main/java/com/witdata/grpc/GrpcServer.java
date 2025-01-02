package com.witdata.grpc;

import com.witdata.grpc.gen.docker.DockerImpl;
import io.grpc.Grpc;
import io.grpc.InsecureServerCredentials;
import io.grpc.Server;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Slf4j
public class GrpcServer {
    private Server server;

    public void start(Integer port) {
        try {
            server = Grpc.newServerBuilderForPort(port, InsecureServerCredentials.create())
                    .addService(new DockerImpl())
                    .build()
                    .start();
            log.info("Server started, listening on {}", port);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        // Runtime.getRuntime().addShutdownHook(
        new Thread(() -> {
            System.err.println("*** shutting down gRPC server since JVM is shutting down");
            try {
                GrpcServer.this.stop();
            } catch (InterruptedException e) {
                e.printStackTrace(System.err);
            }
            System.err.println("*** server shut down");
        });
        new Thread(() -> {
            if (server != null) {
                blockUntilShutdown();
            }
        });
    }

    private void stop() throws InterruptedException {
        if (server != null) {
            server.shutdown().awaitTermination(30, TimeUnit.SECONDS);
        }
    }

    private void blockUntilShutdown() {
        if (server != null) {
            try {
                server.awaitTermination();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void main(String[] args) {
        final GrpcServer server = new GrpcServer();
        server.start(5001);
        server.blockUntilShutdown();
    }
}