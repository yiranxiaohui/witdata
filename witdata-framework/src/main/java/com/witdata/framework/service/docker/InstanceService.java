package com.witdata.framework.service.docker;

import com.witdata.grpc.domain.ClientInfo;

import java.util.List;

public interface InstanceService {
    List<ClientInfo> getInstanceList();

    void send();
}
