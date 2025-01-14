package com.witdata.common.service.sql;

public interface SqlService {
    void createSqlContainer(Long instanceId);

    void startSqlContainer(Long containerId);

    void executeSql();
}
