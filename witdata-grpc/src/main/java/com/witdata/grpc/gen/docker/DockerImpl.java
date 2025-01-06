package com.witdata.grpc.gen.docker;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.exception.GlobalException;
import com.witdata.grpc.docker.RecvService;
import com.witdata.grpc.domain.ClientInfo;
import com.witdata.grpc.domain.GrpcSession;
import com.witdata.grpc.domain.Status;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
public class DockerImpl extends DockerGrpc.DockerImplBase{
    public static Map<Long, GrpcSession> grpcSessionMap = new ConcurrentHashMap<>();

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
        final GrpcSession[] GrpcSession = new GrpcSession[1];
        new Thread(() -> {
            while (true) {
                HealthCheckResponse checkResponse = HealthCheckResponse.newBuilder()
                        .setStatusValue(1)
                        .build();
                try {
                    responseObserver.onNext(checkResponse);
                    Thread.sleep(5000);
                } catch (Exception ignored) {
                    grpcSessionMap.remove(GrpcSession[0].getInstanceId());
                    break;
                }
            }
        }).start();
        return new StreamObserver<>() {
            @Override
            public void onNext(HealthCheckRequest healthCheckRequest) {
                long instanceId = healthCheckRequest.getInstanceId();
                GrpcSession tmp = grpcSessionMap.get(instanceId);
                if (ObjectUtils.isEmpty(tmp)) {
                    log.info("ID = {} 的Docker进行连接", instanceId);
                    tmp = new GrpcSession(instanceId);
                    GrpcSession[0] = tmp;
                    grpcSessionMap.put(instanceId, tmp);
                }
                String status = healthCheckRequest.getStatus();
                ClientInfo clientInfo = JSON.parseObject(status, ClientInfo.class);
                tmp.setClientInfo(clientInfo);
            }

            @Override
            public void onError(Throwable throwable) {

            }

            @Override
            public void onCompleted() {
            }
        };
    }


    public static ExecRequest waitRecv(ExecReply reply) {
//        if (!ObjectUtils.isEmpty(DockerImpl.sender)) {
//            DockerImpl.sender.onNext(reply);
//        }
//        int i = 0;
//        while (i <= 50) {
//            ExecRequest execRequest = dataMap.get(reply.getId());
//            if (ObjectUtils.isEmpty(execRequest)) {
//                try {
//                    Thread.sleep(100);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                i++;
//                continue;
//            }
//            dataMap.remove(execRequest.getId());
//            return execRequest;
//        }
        return null;
    }
}
