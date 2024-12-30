package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserSession;
import com.witdata.common.base.mapper.UserSessionBaseMapper;
import com.witdata.common.base.service.UserSessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户会话表 服务层实现。
 *
 * @author admin
 * @since 2024-12-30
 */
@Service
public class UserSessionBaseServiceImpl extends ServiceImpl<UserSessionBaseMapper, TUserSession> implements UserSessionBaseService {

}
