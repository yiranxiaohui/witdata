package com.witdata.grpc.service;

import com.alibaba.fastjson2.JSON;
import com.witdata.grpc.domain.GrpcSession;
import com.witdata.grpc.domain.InstanceDto;
import com.witdata.grpc.domain.Status;
import com.witdata.grpc.gen.docker.*;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@RequiredArgsConstructor
public class DockerImpl extends DockerGrpc.DockerImplBase {
    public static Map<Long, GrpcSession> grpcSessionMap = new ConcurrentHashMap<>();
    private final GrpcInstanceService grpcInstanceService;

    @Override
    public StreamObserver<ExecRequest> exec(StreamObserver<ExecReply> responseObserver) {
        responseObserver.onNext(ExecReply.newBuilder().build());
        return new StreamObserver<>() {
            @Override
            public void onNext(ExecRequest execRequest) {
                log.info("execRequest = {}", execRequest);
                Long id = execRequest.getId();
                if (ObjectUtils.isEmpty(id)) return;
                GrpcSession grpcSession = grpcSessionMap.get(execRequest.getInstanceId());
                if (!ObjectUtils.isEmpty(grpcSession)) {
                    if (execRequest.getType().startsWith("hello")) {
                        grpcSession.setSender(responseObserver);
                    } else if (execRequest.getType().startsWith("/execute/recv")) {
                        String data = execRequest.getStatus();
                        RecvService.send(data);
                    } else {
                        String data = execRequest.getStatus();
                        Status status = grpcSession.getData().get(id);
                        synchronized (status) {
                            status.setData(data);
                            status.notify();
                        }
                    }
                }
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
    public StreamObserver<HealthCheckRequest> check(StreamObserver<HealthCheckResponse> responseObserver) {
        new Thread(() -> {
            while (true) {
                HealthCheckResponse checkResponse = HealthCheckResponse.newBuilder()
                        .setStatusValue(2)
                        .build();
                try {
                    responseObserver.onNext(checkResponse);
                    Thread.sleep(5000);
                } catch (Exception ignored) {
                    break;
                }
            }
        }).start();
        return new StreamObserver<>() {
            @Override
            public void onNext(HealthCheckRequest healthCheckRequest) {
                if (healthCheckRequest.getInstanceId() == 0) {
                    Long instanceId = grpcInstanceService.create(healthCheckRequest.getStatus());
                    responseObserver.onNext(HealthCheckResponse.newBuilder()
                            .setInstanceId(instanceId)
                            .setStatusValue(0)
                            .build());
                    return;
                }
                long instanceId = healthCheckRequest.getInstanceId();
                GrpcSession tmp = grpcSessionMap.get(instanceId);
                if (ObjectUtils.isEmpty(tmp)) {
                    log.info("ID = {} 的Docker实例进行连接", instanceId);
                    tmp = new GrpcSession(instanceId);
                    grpcSessionMap.put(instanceId, tmp);
                }
                String status = healthCheckRequest.getStatus();
                InstanceDto instanceDto = JSON.parseObject(status, InstanceDto.class);
                tmp.setInstanceDto(instanceDto);
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {
            }
        };
    }
}
