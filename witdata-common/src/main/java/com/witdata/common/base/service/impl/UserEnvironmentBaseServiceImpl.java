package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserEnvironment;
import com.witdata.common.base.mapper.UserEnvironmentBaseMapper;
import com.witdata.common.base.service.UserEnvironmentBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户环境表 服务层实现。
 *
 * @author admin
 * @since 2025-02-17
 */
@Service
public class UserEnvironmentBaseServiceImpl extends ServiceImpl<UserEnvironmentBaseMapper, TUserEnvironment> implements UserEnvironmentBaseService {

}
