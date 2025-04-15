package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSubjectSet;
import com.witdata.mysql.base.mapper.SubjectSetBaseMapper;
import com.witdata.mysql.base.service.SubjectSetBaseService;
import org.springframework.stereotype.Service;

/**
 * 题目集表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class SubjectSetBaseServiceImpl extends ServiceImpl<SubjectSetBaseMapper, TSubjectSet> implements SubjectSetBaseService {

}
