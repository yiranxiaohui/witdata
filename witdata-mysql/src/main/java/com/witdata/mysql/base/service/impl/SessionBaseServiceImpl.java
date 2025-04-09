package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSession;
import com.witdata.mysql.base.mapper.SessionBaseMapper;
import com.witdata.mysql.base.service.SessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户会话表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class SessionBaseServiceImpl extends ServiceImpl<SessionBaseMapper, TSession> implements SessionBaseService {

}
