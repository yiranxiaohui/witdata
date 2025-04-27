package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCourses;
import com.witdata.mysql.base.mapper.CoursesBaseMapper;
import com.witdata.mysql.base.service.CoursesBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程表 服务层实现。
 *
 * @author admin
 * @since 2025-04-20
 */
@Service
public class CoursesBaseServiceImpl extends ServiceImpl<CoursesBaseMapper, TCourses> implements CoursesBaseService {

}
