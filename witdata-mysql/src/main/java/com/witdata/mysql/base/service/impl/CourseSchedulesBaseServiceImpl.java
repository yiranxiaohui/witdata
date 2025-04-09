package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCourseSchedules;
import com.witdata.mysql.base.mapper.CourseSchedulesBaseMapper;
import com.witdata.mysql.base.service.CourseSchedulesBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程时间表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class CourseSchedulesBaseServiceImpl extends ServiceImpl<CourseSchedulesBaseMapper, TCourseSchedules> implements CourseSchedulesBaseService {

}
