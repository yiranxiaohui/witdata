package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TInstance;
import com.witdata.mysql.base.mapper.InstanceBaseMapper;
import com.witdata.mysql.base.service.InstanceBaseService;
import org.springframework.stereotype.Service;

/**
 * 实例表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class InstanceBaseServiceImpl extends ServiceImpl<InstanceBaseMapper, TInstance> implements InstanceBaseService {

}
