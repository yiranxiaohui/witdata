package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.base.mapper.UserBaseMapper;
import com.witdata.common.base.service.UserBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2025-03-03
 */
@Service
public class UserBaseServiceImpl extends ServiceImpl<UserBaseMapper, TUser> implements UserBaseService {

}
