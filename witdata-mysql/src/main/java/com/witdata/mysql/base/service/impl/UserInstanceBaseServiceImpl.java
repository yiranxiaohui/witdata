package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUserInstance;
import com.witdata.mysql.base.mapper.UserInstanceBaseMapper;
import com.witdata.mysql.base.service.UserInstanceBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户实例表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class UserInstanceBaseServiceImpl extends ServiceImpl<UserInstanceBaseMapper, TUserInstance> implements UserInstanceBaseService {

}
