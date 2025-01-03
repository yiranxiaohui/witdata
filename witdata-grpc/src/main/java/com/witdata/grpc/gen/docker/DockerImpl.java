package com.witdata.grpc.gen.docker;

import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class DockerImpl extends DockerGrpc.DockerImplBase{

    public static StreamObserver<ExecReply> sender;
    public static Map<Long, ExecRequest> dataMap = new ConcurrentHashMap<>();

    @Override
    public StreamObserver<ExecRequest> exec(StreamObserver<ExecReply> responseObserver) {
        return new StreamObserver<>() {
            @Override
            public void onNext(ExecRequest execRequest) {
                sender = responseObserver;
                String type = execRequest.getType();
                log.info(execRequest.getType());
                if (!StringUtils.hasLength(type)) {
                    log.error("Grpc请求类型为空！");
                    return;
                }
                dataMap.put(execRequest.getId(), execRequest);
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {

            }
        };
    }

    @Override
    public void check(HealthCheckRequest request, StreamObserver<HealthCheckResponse> responseObserver) {
        new Thread(() -> {
            HealthCheckResponse checkResponse = HealthCheckResponse.newBuilder()
                    .setStatusValue(1)
                    .build();
            responseObserver.onNext(checkResponse);
            responseObserver.onCompleted();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }

    public static ExecRequest waitRecv(ExecReply reply) {
        if (!ObjectUtils.isEmpty(DockerImpl.sender)) {
            DockerImpl.sender.onNext(reply);
        }
        int i = 0;
        while (i <= 50) {
            ExecRequest execRequest = dataMap.get(reply.getId());
            if (ObjectUtils.isEmpty(execRequest)) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                i++;
                continue;
            }
            dataMap.remove(execRequest.getId());
            return execRequest;
        }
        return null;
    }
}
