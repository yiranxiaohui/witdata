package com.witdata.framework.service.docker.impl;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.docker.Container;
import com.witdata.common.domain.docker.Filter;
import com.witdata.common.domain.dto.InstanceContainerDto;
import com.witdata.common.domain.dto.InstanceDto;
import com.witdata.common.exception.GlobalException;
import com.witdata.framework.service.docker.ContainerService;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.producer.InstanceProducer;
import com.witdata.rabbit.service.InstanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ContainerServiceImpl implements ContainerService {
    private final InstanceService instanceService;
    private final InstanceProducer instanceProducer;

    @Override
    public Container createContainer(Long instanceId, String image) {
        String containerName = UUID.randomUUID().toString().replace("-", "");
        return createContainer(instanceId, image, containerName);
    }

    @Override
    public Container createContainer(Long instanceId, String image, String containerName) {
        String data = createContainer(InstanceContainerDto.builder()
                .name(containerName)
                .image(image)
                .instanceId(instanceId)
                .build());
        return JSON.parseObject(data, Container.class);
    }

    @Override
    public String createContainer(InstanceContainerDto instanceContainerDto) {
        InstanceContainerDto containerDto = checkName(instanceContainerDto);
        return instanceProducer.send(containerDto.getInstanceId(), Handle.CreateContainer, Container.builder()
                .image(containerDto.getImage())
                .name(containerDto.getName())
                .build());
    }

    @Override
    public void startContainer(InstanceContainerDto instanceContainerDto) {
        if (ObjectUtils.isEmpty(instanceContainerDto.getContainerId())) throw new GlobalException(Status.PARAMERROR);
        InstanceContainerDto containerDto = checkName(instanceContainerDto);
        instanceProducer.send(containerDto.getInstanceId(), Handle.StartContainer, Container.builder()
                .id(containerDto.getContainerId())
                .build());
    }

    @Override
    public List<Container> getContainerList(Long instanceId) {
        InstanceDto instanceDto = instanceService.getInstanceById(instanceId);
        if (ObjectUtils.isEmpty(instanceDto)) throw new GlobalException(Status.INSTANCEISNOTEXISTS);
        if (instanceDto.getStatus().equals(InstanceDto.Status.Offline)) throw new GlobalException(Status.INSTANCEOFFLINE);
        String data = instanceProducer.send(instanceId, Handle.GetContainerList, Filter.builder()
                .build());
        return JSON.parseArray(data, Container.class);
    }

    @Override
    @Transactional
    public void removeContainer(InstanceContainerDto instanceContainerDto) {
        InstanceContainerDto containerDto = checkName(instanceContainerDto);
        instanceProducer.send(containerDto.getInstanceId(), Handle.RemoveContainer, Container.builder()
                .id(containerDto.getContainerId())
                .build());
    }

    @Override
    public void stopContainer(InstanceContainerDto instanceContainerDto) {
        InstanceContainerDto containerDto = checkName(instanceContainerDto);
        instanceProducer.send(containerDto.getInstanceId(), Handle.StopContainer, Container.builder()
                .id(containerDto.getContainerId())
                .build());
    }

    @Override
    public Container getContainerStatus(Long instanceId, String containerId) {
        InstanceDto instanceDto = instanceService.getInstanceById(instanceId);
        if (ObjectUtils.isEmpty(instanceDto)) throw new GlobalException(Status.INSTANCEISNOTEXISTS);
        if (instanceDto.getStatus().equals(InstanceDto.Status.Offline)) throw new GlobalException(Status.INSTANCEOFFLINE);
        String data = instanceProducer.send(instanceId, Handle.GetContainerStatus, Container.builder()
                        .id(containerId)
                .build());
        return JSON.parseObject(data, Container.class);
    }

    public InstanceContainerDto checkName(InstanceContainerDto instanceContainerDto) {
        if (!StringUtils.hasText(instanceContainerDto.getName())) {
            instanceContainerDto.setName(UUID.randomUUID().toString().replaceAll("-", ""));
        }
        return instanceContainerDto;
    }
}
