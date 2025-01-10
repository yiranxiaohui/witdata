package com.witdata.grpc.domain;

import com.witdata.grpc.gen.docker.ExecReply;
import io.grpc.stub.StreamObserver;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class GrpcSession {
    private Long instanceId;
    private InstanceDto instanceDto;
    private StreamObserver<ExecReply> sender;
    private Map<Long, Status> data = new HashMap<>();

    public GrpcSession(Long instanceId) {
        this.instanceId = instanceId;
    }
}
