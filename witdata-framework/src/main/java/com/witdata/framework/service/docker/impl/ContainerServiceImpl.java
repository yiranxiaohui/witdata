package com.witdata.framework.service.docker.impl;

import com.witdata.framework.service.docker.ContainerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ContainerServiceImpl implements ContainerService {

    @Override
    public void createContainer(Long instanceId, String image, String containerName) {
    }
}
