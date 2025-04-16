package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TSubject;
import com.witdata.mysql.base.mapper.SubjectBaseMapper;
import com.witdata.mysql.base.service.SubjectBaseService;
import org.springframework.stereotype.Service;

/**
 * 题单表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class SubjectBaseServiceImpl extends ServiceImpl<SubjectBaseMapper, TSubject> implements SubjectBaseService {

}
