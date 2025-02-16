package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TRolePerm;
import com.witdata.common.base.mapper.RolePermBaseMapper;
import com.witdata.common.base.service.RolePermBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色权限表 服务层实现。
 *
 * @author admin
 * @since 2025-02-15
 */
@Service
public class RolePermBaseServiceImpl extends ServiceImpl<RolePermBaseMapper, TRolePerm> implements RolePermBaseService {

}
