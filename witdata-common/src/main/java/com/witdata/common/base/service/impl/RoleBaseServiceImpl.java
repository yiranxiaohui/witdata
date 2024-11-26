package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TRole;
import com.witdata.common.base.mapper.RoleBaseMapper;
import com.witdata.common.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2024-11-19
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleBaseMapper, TRole> implements RoleBaseService {

}
