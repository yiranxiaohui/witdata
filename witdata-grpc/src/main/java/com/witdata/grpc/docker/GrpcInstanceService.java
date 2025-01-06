package com.witdata.grpc.docker;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.exception.GlobalException;
import com.witdata.grpc.domain.GrpcSession;
import com.witdata.grpc.domain.Status;
import com.witdata.grpc.gen.docker.DockerImpl;
import com.witdata.grpc.gen.docker.ExecReply;
import io.grpc.stub.StreamObserver;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

@Service
public class GrpcInstanceService {
    public List<GrpcSession> getGrpcInstanceList() {
        List<GrpcSession> list = new ArrayList<>();
        if (!ObjectUtils.isEmpty(DockerImpl.grpcSessionMap)) {
            DockerImpl.grpcSessionMap.forEach((key, value) -> {
                list.add(value);
            });
        }
        return list;
    }

    public <T> String send(Long instanceId, Long id, String type,T data) {
        ExecReply execReply;
        // 序列化数据
        if (!ObjectUtils.isEmpty(data)) {
            String statusJson = JSON.toJSONString(data);
            if (data.getClass() == String.class) {
                statusJson = (String) data;
            }
            // 组装Grpc消息，每个消息带有一个消息ID，用于区分
            execReply = ExecReply.newBuilder()
                    .setId(id)
                    .setType(type)
                    .setStatus(statusJson)
                    .build();
        } else {
            execReply = ExecReply.newBuilder()
                    .setId(id)
                    .setType(type)
                    .build();
        }
        // 往SessionMap里获取实例会话
        GrpcSession grpcSession = DockerImpl.grpcSessionMap.get(instanceId);
        if (!ObjectUtils.isEmpty(grpcSession)) {
            // 获取消息发送者
            StreamObserver<ExecReply> sender = grpcSession.getSender();
            // 发送消息
            sender.onNext(execReply);
            // 获取消息ID
            Status status = Status.builder().build();
            grpcSession.getData().put(id, status);
            synchronized (status) {
                try {
                    status.wait();
                    String msg = status.getData();
                    grpcSession.getData().remove(id);
                    return msg;
                } catch (InterruptedException e) {
                    throw new GlobalException(com.witdata.common.domain.Status.SERVERERROR);
                }
            }
        }
        return null;
    }
}
