package com.witdata.framework.service.docker;

public interface ContainerService {

    void createContainer(Long instanceId, String image, String containerName);

}
