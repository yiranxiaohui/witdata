package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserInstance;
import com.witdata.common.base.mapper.UserInstanceBaseMapper;
import com.witdata.common.base.service.UserInstanceBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户实例表 服务层实现。
 *
 * @author admin
 * @since 2025-02-21
 */
@Service
public class UserInstanceBaseServiceImpl extends ServiceImpl<UserInstanceBaseMapper, TUserInstance> implements UserInstanceBaseService {

}
