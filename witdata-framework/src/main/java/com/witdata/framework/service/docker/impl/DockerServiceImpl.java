package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.base.service.UserDockerBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.IdUtils;
import com.witdata.framework.domain.dto.docker.InstanceContainerDto;
import com.witdata.grpc.domain.Container;
import com.witdata.grpc.domain.CreateContainer;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.grpc.docker.GrpcInstanceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class DockerServiceImpl implements DockerService {
    private final IdUtils idUtils;
    private final UserDockerBaseService userDockerBaseService;
    private final GrpcInstanceService grpcInstanceService;

    public Container createContainer(Long instanceId, String image, String containerName) {
        CreateContainer createContainer = CreateContainer.builder()
                .image(image)
                .name(containerName)
                .build();
        String data = grpcInstanceService.send(instanceId, IdUtils.createId(),"/container/create", createContainer);
        Container container = JSON.parseObject(data, Container.class);
        return container;
    }

    @Override
    public void startContainer(InstanceContainerDto instanceContainerDto) {
        Container container = Container.builder()
                .id(instanceContainerDto.getContainerId())
                .build();
        grpcInstanceService.send(instanceContainerDto.getInstanceId(), IdUtils.createId(), "/container/start", container.toString());
    }

    @Override
    public List<Container> getContainerList(Long instanceId) {
        String data = grpcInstanceService.send(instanceId, IdUtils.createId(), "/container/list", null);
        return JSON.parseArray(data, Container.class);
    }

    @Override
    @Transactional
    public void removeContainer(InstanceContainerDto instanceContainerDto) {
        Container container = Container.builder()
                .id(instanceContainerDto.getContainerId())
                .build();
        grpcInstanceService.send(instanceContainerDto.getInstanceId(), IdUtils.createId(), "/container/remove", container.toString());
    }

    @Override
    public void stopContainer(InstanceContainerDto instanceContainerDto) {
        if (ObjectUtils.isEmpty(instanceContainerDto)) throw new GlobalException(Status.DOCKERCONTAINERIDERROR);
        Container container = Container.builder()
                .id(instanceContainerDto.getContainerId())
                .build();
        grpcInstanceService.send(instanceContainerDto.getInstanceId(), IdUtils.createId(), "/container/stop", container.toString());
    }
}
