package com.witdata.common.service.course.impl;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.CourseDto;
import com.witdata.common.domain.vo.CourseVo;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.UserMapper;
import com.witdata.common.service.course.CourseService;
import com.witdata.common.util.IdUtils;
import com.witdata.mysql.base.service.CoursesBaseService;
import com.witdata.mysql.base.service.UserBaseService;
import com.witdata.mysql.base.service.CourseMembersBaseService;
import com.witdata.mysql.base.service.CourseSchedulesBaseService;
import com.witdata.mysql.domain.entity.TCourseMembers;
import com.witdata.mysql.domain.entity.TUser;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@Slf4j
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CoursesBaseService coursesBaseService;
    private final UserBaseService userBaseService;
    private final CourseMembersBaseService courseMembersBaseService;
    private final CourseSchedulesBaseService courseSchedulesBaseService;

    @Override
    public Boolean createCourse(CourseDto courseDto) {
        return coursesBaseService.save(courseDto.toTCourses());
    }

    @Override
    public Boolean updateCourse(CourseDto courseDto) {
        // 判断课程是否存在
        if (ObjectUtils.isEmpty(courseDto.getId())) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = coursesBaseService.exists(new QueryWrapper().eq("id", courseDto.getId()));
        if (!exists) throw new GlobalException(Status.COURSENOTFOUND);
        // 更新课程
        return coursesBaseService.updateById(courseDto.toTCourses());
    }

    @Override
    public Boolean deleteCourse(Long courseId) {
        // 判断课程是否存在
        if (ObjectUtils.isEmpty(courseId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = coursesBaseService.exists(new QueryWrapper().eq("id", courseId));
        if (!exists) throw new GlobalException(Status.COURSENOTFOUND);
        // 删除课程
        return coursesBaseService.removeById(courseId);
    }

    @Override
    public CourseVo getCourseById(Long courseId) {
        // 判断课程是否存在
        if (ObjectUtils.isEmpty(courseId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = coursesBaseService.exists(new QueryWrapper().eq("id", courseId));
        if (!exists) throw new GlobalException(Status.COURSENOTFOUND);
        // 获取课程
        return new CourseVo(coursesBaseService.getById(courseId));
    }

    @Override
    public Boolean addTeacher(Long courseId, Long teacherId) {
        // 判断教师是否存在
        if (ObjectUtils.isEmpty(teacherId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = userBaseService.exists(new QueryWrapper().eq("id", teacherId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 添加教师
        return courseMembersBaseService.save(new TCourseMembers(IdUtils.createId(), courseId, teacherId, 0, Timestamp.valueOf(LocalDateTime.now()), true));
    }

    @Override
    public Boolean addStudent(Long courseId, Long studentId) {
        // 判断学生是否存在
        if (ObjectUtils.isEmpty(studentId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = userBaseService.exists(new QueryWrapper().eq("id", studentId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 添加学生
        return courseMembersBaseService.save(new TCourseMembers(IdUtils.createId(), courseId, studentId, 1, Timestamp.valueOf(LocalDateTime.now()), true));
    }
    
    @Override
    public Boolean addAssistant(Long courseId, Long assistantId) {
        // 判断助教是否存在
        if (ObjectUtils.isEmpty(assistantId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = userBaseService.exists(new QueryWrapper().eq("id", assistantId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 添加助教
        return courseMembersBaseService.save(new TCourseMembers(IdUtils.createId(), courseId, assistantId, 2, Timestamp.valueOf(LocalDateTime.now()), true));
    }

    @Override
    public Boolean removeTeacher(Long courseId, Long teacherId) {
        // 判断教师是否存在
        if (ObjectUtils.isEmpty(teacherId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = userBaseService.exists(new QueryWrapper().eq("id", teacherId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 删除教师
        return courseMembersBaseService.remove(new QueryWrapper().eq("course_id", courseId).eq("user_id", teacherId));
    }

    @Override
    public Boolean removeAssistant(Long courseId, Long assistantId) {
        // 判断助教是否存在
        if (ObjectUtils.isEmpty(assistantId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("course_id", courseId).eq("user_id", assistantId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 删除助教
        return courseMembersBaseService.remove(new QueryWrapper().eq("course_id", courseId).eq("user_id", assistantId));
    }

    @Override
    public Boolean removeStudent(Long courseId, Long studentId) {
        // 判断学生是否存在
        if (ObjectUtils.isEmpty(studentId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("course_id", courseId).eq("user_id", studentId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 删除学生
        return courseMembersBaseService.remove(new QueryWrapper().eq("course_id", courseId).eq("user_id", studentId));
    }

    @Override
    public List<CourseVo> getUserCourseList(Long userId) {
        // 判断用户是否存在
        if (ObjectUtils.isEmpty(userId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("user_id", userId));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 获取用户课程列表
        List<TCourseMembers> list = courseMembersBaseService.list(new QueryWrapper().eq("user_id", userId));
        List<Long> courseIds = list.stream().map(TCourseMembers::getCourseId).collect(Collectors.toList());
        return coursesBaseService.listByIds(courseIds).stream().map(CourseVo::new).collect(Collectors.toList());
    }

    @Override
    public List<UserVo> getCourseTeacherList(Long teacherId) {
        // 判断教师是否存在
        if (ObjectUtils.isEmpty(teacherId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("user_id", teacherId).eq("role", 0));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 获取教师课程列表
        List<TCourseMembers> list = courseMembersBaseService.list(new QueryWrapper().eq("user_id", teacherId).eq("role", 0));
        List<Long> userIds = list.stream().map(TCourseMembers::getUserId).collect(Collectors.toList());
        List<TUser> tUserList = userBaseService.listByIds(userIds);
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

    @Override
    public List<UserVo> getCourseStudentList(Long studentId) {
        // 判断学生是否存在
        if (ObjectUtils.isEmpty(studentId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("user_id", studentId).eq("role", 1));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 获取学生课程列表
        List<TCourseMembers> list = courseMembersBaseService.list(new QueryWrapper().eq("user_id", studentId).eq("role", 1));
        List<Long> userIds = list.stream().map(TCourseMembers::getUserId).collect(Collectors.toList());
        List<TUser> tUserList = userBaseService.listByIds(userIds);
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

    @Override
    public List<UserVo> getCourseAssistantList(Long assistantId) {
        // 判断助教是否存在
        if (ObjectUtils.isEmpty(assistantId)) throw new GlobalException(Status.PARAMERROR);
        Boolean exists = courseMembersBaseService.exists(new QueryWrapper().eq("user_id", assistantId).eq("role", 2));
        if (!exists) throw new GlobalException(Status.USERNOTFOUND);
        // 获取助教课程列表
        List<TCourseMembers> list = courseMembersBaseService.list(new QueryWrapper().eq("user_id", assistantId).eq("role", 2));
        List<Long> userIds = list.stream().map(TCourseMembers::getUserId).collect(Collectors.toList());
        List<TUser> tUserList = userBaseService.listByIds(userIds);
        return UserMapper.INSTANCE.toUserVoList(tUserList);
    }

}
