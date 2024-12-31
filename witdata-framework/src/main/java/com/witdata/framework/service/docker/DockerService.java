package com.witdata.framework.service.docker;

public interface DockerService {

    void createContainer(String image, String name);

    void startContainer(String containerId);
}
