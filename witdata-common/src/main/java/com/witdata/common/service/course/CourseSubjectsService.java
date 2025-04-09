package com.witdata.common.service.course;

import java.util.List;

import com.witdata.common.domain.vo.CourseSubjectsVo;

public interface CourseSubjectsService {
    
    List<CourseSubjectsVo> getCourseSubjectsList(Long courseId);

    Boolean createCourseSubjects(CourseSubjectsVo courseSubjectsVo);

    Boolean updateCourseSubjects(CourseSubjectsVo courseSubjectsVo);

    Boolean deleteCourseSubjects(Long courseSubjectsId);
}
