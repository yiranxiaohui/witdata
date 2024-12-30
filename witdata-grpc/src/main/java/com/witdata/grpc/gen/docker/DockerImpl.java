package com.witdata.grpc.gen.docker;

import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

@Slf4j
public class DockerImpl extends DockerGrpc.DockerImplBase{


    @Override
    public StreamObserver<ExecRequest> exec(StreamObserver<ExecReply> responseObserver) {
        return new StreamObserver<>() {
            @Override
            public void onNext(ExecRequest execRequest) {
                String type = execRequest.getType();
                log.info(execRequest.getType());
                if (!StringUtils.hasLength(type)) {
                    log.error("Grpc请求类型为空！");
                    return;
                }
                if (type.startsWith("hello")) {
                    responseObserver.onNext(ExecReply.newBuilder().setMessage("hello").build());
                    new Thread(() -> {
                        while (true) {
                            responseObserver.onNext(ExecReply.newBuilder().setMessage("hello").build());
                            log.info("执行成功！");
                            try {
                                Thread.sleep(1000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }).start();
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


}
