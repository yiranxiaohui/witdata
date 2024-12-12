package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TPerm;
import com.witdata.common.base.mapper.PermBaseMapper;
import com.witdata.common.base.service.PermBaseService;
import org.springframework.stereotype.Service;

/**
 * 权限表 服务层实现。
 *
 * @author admin
 * @since 2024-12-09
 */
@Service
public class PermBaseServiceImpl extends ServiceImpl<PermBaseMapper, TPerm> implements PermBaseService {

}
