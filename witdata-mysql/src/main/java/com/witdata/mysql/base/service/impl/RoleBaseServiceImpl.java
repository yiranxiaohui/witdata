package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TRole;
import com.witdata.mysql.base.mapper.RoleBaseMapper;
import com.witdata.mysql.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author admin
 * @since 2025-03-14
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleBaseMapper, TRole> implements RoleBaseService {

}
