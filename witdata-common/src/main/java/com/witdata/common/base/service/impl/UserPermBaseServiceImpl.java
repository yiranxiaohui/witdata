package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserPerm;
import com.witdata.common.base.mapper.UserPermBaseMapper;
import com.witdata.common.base.service.UserPermBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户权限表 服务层实现。
 *
 * @author admin
 * @since 2024-12-09
 */
@Service
public class UserPermBaseServiceImpl extends ServiceImpl<UserPermBaseMapper, TUserPerm> implements UserPermBaseService {

}
