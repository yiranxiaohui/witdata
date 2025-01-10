package com.witdata.framework.service.docker.impl;

import com.witdata.framework.service.docker.ContainerService;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContainerServiceImpl implements ContainerService {
    private final InstanceProducer instanceProducer;

    @Override
    public void createContainer(Long instanceId, String image, String containerName) {
//        Container container = Container.builder()
//                .image(image)
//                .build();
//        instanceProducer.send(instanceId, InstanceHandle.CREATE_CONTAINER, HandleStatus.builder()
//                        .id(IdUtils.createId())
//                        .message(JSON.toJSONString(container))
//                .build());
    }
}
