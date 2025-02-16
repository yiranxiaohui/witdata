package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserFollow;
import com.witdata.common.base.mapper.UserFollowBaseMapper;
import com.witdata.common.base.service.UserFollowBaseService;
import org.springframework.stereotype.Service;

/**
 * 关注表 服务层实现。
 *
 * @author admin
 * @since 2025-02-15
 */
@Service
public class UserFollowBaseServiceImpl extends ServiceImpl<UserFollowBaseMapper, TUserFollow> implements UserFollowBaseService {

}
