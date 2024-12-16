package com.witdata.framework.service.sql.impl;

import com.github.dockerjava.api.command.CreateContainerResponse;
import com.witdata.common.util.DockerUtils;
import com.witdata.framework.service.sql.SqlService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class SqlServiceImpl implements SqlService {
    @Value("${docker.mysqlImage}")
    private String mysqlImage;

    @Override
    public void createSqlContainer() {
        System.out.println("mysqlImage = " + mysqlImage);
        CreateContainerResponse container = DockerUtils.createContainer(mysqlImage);
        System.out.println("container = " + container);
        String id = container.getId();
        System.out.println("id = " + id);

    }
}
