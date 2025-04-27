package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUser;
import com.witdata.mysql.base.mapper.UserBaseMapper;
import com.witdata.mysql.base.service.UserBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2025-04-20
 */
@Service
public class UserBaseServiceImpl extends ServiceImpl<UserBaseMapper, TUser> implements UserBaseService {

}
