package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TSubject;
import com.witdata.common.base.mapper.SubjectBaseMapper;
import com.witdata.common.base.service.SubjectBaseService;
import org.springframework.stereotype.Service;

/**
 * 题目表 服务层实现。
 *
 * @author admin
 * @since 2025-03-03
 */
@Service
public class SubjectBaseServiceImpl extends ServiceImpl<SubjectBaseMapper, TSubject> implements SubjectBaseService {

}
