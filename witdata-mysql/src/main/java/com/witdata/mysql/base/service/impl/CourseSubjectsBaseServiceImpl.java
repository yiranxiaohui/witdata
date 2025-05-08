package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCourseSubjects;
import com.witdata.mysql.base.mapper.CourseSubjectsBaseMapper;
import com.witdata.mysql.base.service.CourseSubjectsBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程题单表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class CourseSubjectsBaseServiceImpl extends ServiceImpl<CourseSubjectsBaseMapper, TCourseSubjects> implements CourseSubjectsBaseService {

}
