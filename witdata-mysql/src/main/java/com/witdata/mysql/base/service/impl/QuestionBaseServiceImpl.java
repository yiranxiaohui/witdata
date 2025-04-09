package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TQuestion;
import com.witdata.mysql.base.mapper.QuestionBaseMapper;
import com.witdata.mysql.base.service.QuestionBaseService;
import org.springframework.stereotype.Service;

/**
 * 题目表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class QuestionBaseServiceImpl extends ServiceImpl<QuestionBaseMapper, TQuestion> implements QuestionBaseService {

}
