package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSubjectQuestion;
import com.witdata.mysql.base.mapper.SubjectQuestionBaseMapper;
import com.witdata.mysql.base.service.SubjectQuestionBaseService;
import org.springframework.stereotype.Service;

/**
 * 题单题目表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class SubjectQuestionBaseServiceImpl extends ServiceImpl<SubjectQuestionBaseMapper, TSubjectQuestion> implements SubjectQuestionBaseService {

}
