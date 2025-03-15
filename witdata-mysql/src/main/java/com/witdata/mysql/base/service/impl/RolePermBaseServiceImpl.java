package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TRolePerm;
import com.witdata.mysql.base.mapper.RolePermBaseMapper;
import com.witdata.mysql.base.service.RolePermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2025-03-14
 */
@Service
public class RolePermBaseServiceImpl extends ServiceImpl<RolePermBaseMapper, TRolePerm> implements RolePermBaseService {

}
