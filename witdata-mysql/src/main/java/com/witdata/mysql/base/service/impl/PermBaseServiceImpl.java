package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TPerm;
import com.witdata.mysql.base.mapper.PermBaseMapper;
import com.witdata.mysql.base.service.PermBaseService;
import org.springframework.stereotype.Service;

/**
 * 权限表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class PermBaseServiceImpl extends ServiceImpl<PermBaseMapper, TPerm> implements PermBaseService {

}
