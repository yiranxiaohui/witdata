package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TLog;
import com.witdata.mysql.base.mapper.LogBaseMapper;
import com.witdata.mysql.base.service.LogBaseService;
import org.springframework.stereotype.Service;

/**
 * 日志表 服务层实现。
 *
 * @author admin
 * @since 2025-03-13
 */
@Service
public class LogBaseServiceImpl extends ServiceImpl<LogBaseMapper, TLog> implements LogBaseService {

}
