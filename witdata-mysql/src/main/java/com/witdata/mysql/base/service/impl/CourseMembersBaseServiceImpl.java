package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCourseMembers;
import com.witdata.mysql.base.mapper.CourseMembersBaseMapper;
import com.witdata.mysql.base.service.CourseMembersBaseService;
import org.springframework.stereotype.Service;

/**
 * 课程成员表 服务层实现。
 *
 * @author admin
 * @since 2025-04-20
 */
@Service
public class CourseMembersBaseServiceImpl extends ServiceImpl<CourseMembersBaseMapper, TCourseMembers> implements CourseMembersBaseService {

}
