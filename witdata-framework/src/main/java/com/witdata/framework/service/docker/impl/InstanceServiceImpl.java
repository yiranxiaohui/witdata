package com.witdata.framework.service.docker.impl;

import com.witdata.framework.service.docker.InstanceService;
import com.witdata.grpc.docker.GrpcInstanceService;
import com.witdata.grpc.domain.ClientInfo;
import com.witdata.grpc.domain.GrpcSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InstanceServiceImpl implements InstanceService {
    private final GrpcInstanceService grpcInstanceService;

    @Override
    public List<ClientInfo> getInstanceList() {
        List<GrpcSession> grpcInstanceList = grpcInstanceService.getGrpcInstanceList();
        return grpcInstanceList.stream().map(GrpcSession::getClientInfo).toList();
    }

    @Override
    public void send() {

    }
}
