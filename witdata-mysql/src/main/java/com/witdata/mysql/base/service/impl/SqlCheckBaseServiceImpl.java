package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSqlCheck;
import com.witdata.mysql.base.mapper.SqlCheckBaseMapper;
import com.witdata.mysql.base.service.SqlCheckBaseService;
import org.springframework.stereotype.Service;

/**
 * SQL语句检查表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class SqlCheckBaseServiceImpl extends ServiceImpl<SqlCheckBaseMapper, TSqlCheck> implements SqlCheckBaseService {

}
