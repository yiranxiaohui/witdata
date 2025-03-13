package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUserRole;
import com.witdata.mysql.base.mapper.UserRoleBaseMapper;
import com.witdata.mysql.base.service.UserRoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户角色表 服务层实现。
 *
 * @author admin
 * @since 2025-03-13
 */
@Service
public class UserRoleBaseServiceImpl extends ServiceImpl<UserRoleBaseMapper, TUserRole> implements UserRoleBaseService {

}
