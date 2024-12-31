package com.witdata.framework.service.docker;

import com.witdata.common.domain.dto.UserContainerDto;

import java.util.List;

public interface DockerService {

    void createContainer(String image, String name);

    void startContainer(Long containerId);

    List<UserContainerDto> getContainerList();

    void removeContainer(Long containerId);

    void stopContainer(Long containerId);

}