package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSessionMessage;
import com.witdata.mysql.base.mapper.SessionMessageBaseMapper;
import com.witdata.mysql.base.service.SessionMessageBaseService;
import org.springframework.stereotype.Service;

/**
 * 会话消息表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class SessionMessageBaseServiceImpl extends ServiceImpl<SessionMessageBaseMapper, TSessionMessage> implements SessionMessageBaseService {

}
