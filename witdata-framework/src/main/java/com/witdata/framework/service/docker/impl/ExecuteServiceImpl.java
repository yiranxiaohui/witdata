package com.witdata.framework.service.docker.impl;

import com.witdata.common.base.service.DockerExecuteBaseService;
import com.witdata.common.domain.dto.ExecuteDto;
import com.witdata.common.domain.dto.InstanceContainerDto;
import com.witdata.framework.service.docker.ExecuteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExecuteServiceImpl implements ExecuteService {
    private final DockerExecuteBaseService dockerExecuteBaseService;

    @Override
    public String createExecute(InstanceContainerDto instanceContainerDto) {
        return null;
    }

    @Override
    public void startExecute(ExecuteDto executeDto) {

    }

    @Override
    public void sendCommand(ExecuteDto executeDto) {

    }
}
