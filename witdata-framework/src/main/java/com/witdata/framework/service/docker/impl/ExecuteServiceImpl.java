package com.witdata.framework.service.docker.impl;

import com.witdata.common.base.service.DockerExecuteBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.entity.TDockerExecute;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.domain.dto.docker.ExecuteDto;
import com.witdata.framework.domain.dto.docker.InstanceContainerDto;
import com.witdata.framework.service.docker.ExecuteService;
import com.witdata.grpc.service.GrpcInstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ExecuteServiceImpl implements ExecuteService {
    private final GrpcInstanceService grpcInstanceService;
    private final DockerExecuteBaseService dockerExecuteBaseService;

    @Override
    public String createExecute(InstanceContainerDto instanceContainerDto) {
        String executeId = grpcInstanceService.send(
                instanceContainerDto.getInstanceId(),
                IdUtils.createId(), "/execute/create",
                instanceContainerDto.getContainerId()
        );
        boolean save = dockerExecuteBaseService.save(TDockerExecute.builder()
                .id(executeId)
                .instanceId(instanceContainerDto.getInstanceId())
                .containerId(instanceContainerDto.getContainerId())
                .created(LocalDateTime.now())
                .build());
        if (!save) throw new GlobalException(Status.SERVERERROR);
        return executeId;
    }

    @Override
    public void startExecute(ExecuteDto executeDto) {
        if (ObjectUtils.isEmpty(executeDto.getExecuteId())) throw new GlobalException(Status.PARAMERROR);
        grpcInstanceService.send(
                executeDto.getInstanceId(),
                IdUtils.createId(), "/execute/start",
                executeDto.getExecuteId()
        );
    }

    @Override
    public void sendCommand(ExecuteDto executeDto) {
        grpcInstanceService.send(
                executeDto.getInstanceId(),
                IdUtils.createId(), "/execute/run",
                executeDto
        );
    }
}
