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
