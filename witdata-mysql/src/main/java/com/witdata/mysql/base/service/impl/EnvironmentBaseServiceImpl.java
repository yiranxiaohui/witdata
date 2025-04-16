package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TEnvironment;
import com.witdata.mysql.base.mapper.EnvironmentBaseMapper;
import com.witdata.mysql.base.service.EnvironmentBaseService;
import org.springframework.stereotype.Service;

/**
 * 环境表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class EnvironmentBaseServiceImpl extends ServiceImpl<EnvironmentBaseMapper, TEnvironment> implements EnvironmentBaseService {

}
