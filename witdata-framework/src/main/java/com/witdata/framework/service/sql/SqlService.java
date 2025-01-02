package com.witdata.framework.service.sql;

public interface SqlService {
    void createSqlContainer();

    void startSqlContainer(Long containerId);

    void executeSql();
}
