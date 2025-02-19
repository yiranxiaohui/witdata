package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TEnvironment;
import com.witdata.common.base.mapper.EnvironmentBaseMapper;
import com.witdata.common.base.service.EnvironmentBaseService;
import org.springframework.stereotype.Service;

/**
 * 环境表 服务层实现。
 *
 * @author admin
 * @since 2025-02-19
 */
@Service
public class EnvironmentBaseServiceImpl extends ServiceImpl<EnvironmentBaseMapper, TEnvironment> implements EnvironmentBaseService {

}
