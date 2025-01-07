package com.witdata.framework.service.sql.impl;

import com.witdata.grpc.domain.Container;
import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.service.sql.SqlService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class SqlServiceImpl implements SqlService {
    @Value("${docker.mysqlImage}")
    private String mysqlImage;
    private final DockerService dockerService;

    @Override
    public void createSqlContainer(Long instanceId) {
//        String name = UUID.randomUUID().toString().replace("-", "");
//        Container container = dockerService.createContainer(instanceId, mysqlImage, name);
//        dockerService.startContainer(instanceId, name);
//        dockerService.create_execute(instanceId, name);
//        dockerService.start_execute(instanceId, name, "ls");
    }

    @Override
    public void startSqlContainer(Long containerId) {
        Long id = IdUtils.createId();
//        dockerService.startContainer(id, containerId);
    }

    @Override
    public void executeSql() {
    }
}
