package com.witdata.framework.service.docker;

import com.witdata.common.domain.dto.UserContainerDto;

import java.util.List;

public interface DockerService {

    void createContainer(Long id, String image, String name);

    void startContainer(Long id, Long containerId);

    List<UserContainerDto> getContainerList(Long id);

    void removeContainer(Long id, Long containerId);

    void stopContainer(Long id, Long containerId);

    void create_execute(Long id, String containerName);

    void start_execute(Long id, String containerName, String command);
}