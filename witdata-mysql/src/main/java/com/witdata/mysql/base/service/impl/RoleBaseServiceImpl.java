package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TRole;
import com.witdata.mysql.base.mapper.RoleBaseMapper;
import com.witdata.mysql.base.service.RoleBaseService;
import org.springframework.stereotype.Service;

/**
 * 角色表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class RoleBaseServiceImpl extends ServiceImpl<RoleBaseMapper, TRole> implements RoleBaseService {

}
