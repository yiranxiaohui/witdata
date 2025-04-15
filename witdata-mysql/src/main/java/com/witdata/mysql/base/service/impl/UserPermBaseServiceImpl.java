package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUserPerm;
import com.witdata.mysql.base.mapper.UserPermBaseMapper;
import com.witdata.mysql.base.service.UserPermBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户权限表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class UserPermBaseServiceImpl extends ServiceImpl<UserPermBaseMapper, TUserPerm> implements UserPermBaseService {

}
