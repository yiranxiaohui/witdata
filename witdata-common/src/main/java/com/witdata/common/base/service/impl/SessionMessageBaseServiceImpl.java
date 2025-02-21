package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TSessionMessage;
import com.witdata.common.base.mapper.SessionMessageBaseMapper;
import com.witdata.common.base.service.SessionMessageBaseService;
import org.springframework.stereotype.Service;

/**
 * 会话消息表 服务层实现。
 *
 * @author admin
 * @since 2025-02-21
 */
@Service
public class SessionMessageBaseServiceImpl extends ServiceImpl<SessionMessageBaseMapper, TSessionMessage> implements SessionMessageBaseService {

}
