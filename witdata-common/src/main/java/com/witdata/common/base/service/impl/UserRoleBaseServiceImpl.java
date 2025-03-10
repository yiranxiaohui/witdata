package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserRole;
import com.witdata.common.base.mapper.UserRoleBaseMapper;
import com.witdata.common.base.service.UserRoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户角色表 服务层实现。
 *
 * @author admin
 * @since 2025-03-10
 */
@Service
public class UserRoleBaseServiceImpl extends ServiceImpl<UserRoleBaseMapper, TUserRole> implements UserRoleBaseService {

}
