package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TLog;
import com.witdata.common.base.mapper.LogBaseMapper;
import com.witdata.common.base.service.LogBaseService;
import org.springframework.stereotype.Service;

/**
 * 日志表 服务层实现。
 *
 * @author admin
 * @since 2025-02-19
 */
@Service
public class LogBaseServiceImpl extends ServiceImpl<LogBaseMapper, TLog> implements LogBaseService {

}
