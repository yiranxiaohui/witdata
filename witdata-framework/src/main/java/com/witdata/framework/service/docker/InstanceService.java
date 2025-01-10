package com.witdata.framework.service.docker;

import com.witdata.grpc.domain.InstanceDto;

import java.util.List;

public interface InstanceService {
    List<InstanceDto> getInstanceList();

    InstanceDto registerInstance(InstanceDto instanceDto);
}
