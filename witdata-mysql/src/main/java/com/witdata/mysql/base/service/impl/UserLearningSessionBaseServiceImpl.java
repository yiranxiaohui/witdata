package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUserLearningSession;
import com.witdata.mysql.base.mapper.UserLearningSessionBaseMapper;
import com.witdata.mysql.base.service.UserLearningSessionBaseService;
import org.springframework.stereotype.Service;

/**
 * 学情分析表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class UserLearningSessionBaseServiceImpl extends ServiceImpl<UserLearningSessionBaseMapper, TUserLearningSession> implements UserLearningSessionBaseService {

}
