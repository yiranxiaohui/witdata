package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TSession;
import com.witdata.common.base.mapper.SessionBaseMapper;
import com.witdata.common.base.service.SessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户会话表 服务层实现。
 *
 * @author admin
 * @since 2025-02-17
 */
@Service
public class SessionBaseServiceImpl extends ServiceImpl<SessionBaseMapper, TSession> implements SessionBaseService {

}
