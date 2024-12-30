package com.witdata.framework.service.sql.impl;

import com.witdata.framework.service.docker.DockerService;
import com.witdata.framework.service.sql.SqlService;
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
    public void createSqlContainer() {
        log.info("mysqlImage = {}", mysqlImage);
        dockerService.createContainer(mysqlImage, UUID.randomUUID().toString().replace("-", ""));
//        CreateContainerResponse container = DockerUtils.createContainer(mysqlImage);
//        System.out.println("container = " + container);
//        String id = container.getId();
//        System.out.println("id = " + id);

    }
}
