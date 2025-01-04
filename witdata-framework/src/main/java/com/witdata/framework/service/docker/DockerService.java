package com.witdata.framework.service.docker;

import com.witdata.framework.domain.dto.docker.InstanceContainerDto;
import com.witdata.grpc.domain.Container;

import java.util.List;

public interface DockerService {

    Container createContainer(Long instanceId, String image, String name);

    void startContainer(InstanceContainerDto instanceContainerDto);

    List<Container> getContainerList(Long instanceId);

    void removeContainer(InstanceContainerDto instanceContainerDto);

    void stopContainer(InstanceContainerDto instanceContainerDto);

    void create_execute(Long instanceId, String containerName);

    void start_execute(Long instanceId, String containerName, String command);

}