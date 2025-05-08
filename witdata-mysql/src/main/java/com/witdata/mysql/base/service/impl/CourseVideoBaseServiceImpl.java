package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCourseVideo;
import com.witdata.mysql.base.mapper.CourseVideoBaseMapper;
import com.witdata.mysql.base.service.CourseVideoBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程视频表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class CourseVideoBaseServiceImpl extends ServiceImpl<CourseVideoBaseMapper, TCourseVideo> implements CourseVideoBaseService {

}
