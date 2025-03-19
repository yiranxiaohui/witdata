package com.witdata.common.service.sql.impl;

import com.witdata.common.service.sql.SqlService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class SqlServiceImpl implements SqlService {
    @Override
    public void createSqlContainer(Long instanceId) {
    }

    @Override
    public void startSqlContainer(Long containerId) {
    }

    @Override
    public void executeSql() {
    }
}
