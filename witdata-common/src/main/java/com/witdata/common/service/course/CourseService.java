package com.witdata.common.service.course;

import java.util.List;

import com.witdata.common.domain.dto.CourseDto;
import com.witdata.common.domain.vo.CourseVo;
import com.witdata.common.domain.vo.UserVo;

public interface CourseService {    

    Boolean createCourse(CourseDto courseDto);

    Boolean updateCourse(CourseDto courseDto);

    Boolean deleteCourse(Long courseId);

    CourseVo getCourseById(Long courseId);

    Boolean addTeacher(Long courseId, Long teacherId);

    Boolean addAssistant(Long courseId, Long assistantId);

    Boolean addStudent(Long courseId, Long studentId);

    Boolean removeAssistant(Long courseId, Long assistantId);
    
    Boolean removeTeacher(Long courseId, Long teacherId);

    Boolean removeStudent(Long courseId, Long studentId);

    List<CourseVo> getUserCourseList(Long userId);

    List<UserVo> getCourseTeacherList(Long teacherId);

    List<UserVo> getCourseStudentList(Long studentId);

    List<UserVo> getCourseAssistantList(Long assistantId);
}
