package com.witdata.framework.service.sql.impl;

import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.service.sql.SqlService;
import com.witdata.framework.utils.IdUtls;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class SqlServiceImpl implements SqlService {
    @Value("${docker.mysqlImage}")
    private String mysqlImage;
    private final IdUtls idUtls;
    private final DockerService dockerService;

    @Override
    public void createSqlContainer() {
        String name = UUID.randomUUID().toString().replace("-", "");
        Long id = idUtls.createId();
        log.info("mysqlImage = {}", mysqlImage);
        dockerService.createContainer(id, mysqlImage, name);
        dockerService.startContainer(id, id);
        dockerService.create_execute(id, name);
        System.out.println("create");
        dockerService.start_execute(id, name, "ls");
        dockerService.start_execute(id, name, "ls");
    }

    @Override
    public void startSqlContainer(Long containerId) {
        Long id = idUtls.createId();
        dockerService.startContainer(id, containerId);
    }

    @Override
    public void executeSql() {
    }
}
