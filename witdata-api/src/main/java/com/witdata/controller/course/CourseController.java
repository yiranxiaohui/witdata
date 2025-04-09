package com.witdata.controller.course;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.CourseDto;
import com.witdata.common.domain.vo.CourseVo;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.service.course.CourseService;

import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/classroom/course")
public class CourseController {

    private final CourseService courseService;
    
    @GetMapping("/list/{userId}")
    public Result<List<CourseVo>> getCourseList(@PathVariable String userId) {
        return Result.ok(Status.SUCCESS, courseService.getUserCourseList(Long.valueOf(userId)));
    }

    @GetMapping("/detail/{courseId}")
    public Result<CourseVo> getCourseDetail(@PathVariable String courseId) {
        return Result.ok(Status.SUCCESS, courseService.getCourseById(Long.valueOf(courseId)));
    }

    @PostMapping("/create")
    public Result<String> addCourse(@RequestBody CourseVo courseVo) {
        Boolean exists = courseService.createCourse(new CourseDto(courseVo));
        if (!exists) throw new GlobalException(Status.CREATE_COURSE_FAILED);
        return Result.ok(Status.SUCCESS);
    }
    
    @PutMapping("/update")
    public Result<String> updateCourse(@RequestBody CourseDto courseDto) {
        Boolean exists = courseService.updateCourse(courseDto);
        if (!exists) throw new GlobalException(Status.UPDATE_COURSE_FAILED);
        return Result.ok(Status.SUCCESS);
    }
    
    @DeleteMapping("/delete/{courseId}")
    public Result<String> deleteCourse(@PathVariable String courseId) {
        Boolean exists = courseService.deleteCourse(Long.valueOf(courseId));
        if (!exists) throw new GlobalException(Status.DELETE_COURSE_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/add/{courseId}/{teacherId}")
    public Result<String> addTeacher(@PathVariable Long courseId, @PathVariable Long teacherId) {
        Boolean exists = courseService.addTeacher(courseId, teacherId);
        if (!exists) throw new GlobalException(Status.ADD_TEACHER_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/add/{courseId}/{studentId}")
    public Result<String> addStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Boolean exists = courseService.addStudent(courseId, studentId);
        if (!exists) throw new GlobalException(Status.ADD_STUDENT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/add/{courseId}/{assistantId}")
    public Result<String> addAssistant(@PathVariable Long courseId, @PathVariable Long assistantId) {
        Boolean exists = courseService.addAssistant(courseId, assistantId);
        if (!exists) throw new GlobalException(Status.ADD_ASSISTANT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/remove/{courseId}/{teacherId}")
    public Result<String> removeTeacher(@PathVariable Long courseId, @PathVariable Long teacherId) {
        Boolean exists = courseService.removeTeacher(courseId, teacherId);
        if (!exists) throw new GlobalException(Status.REMOVE_TEACHER_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/remove/{courseId}/{studentId}")
    public Result<String> removeStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Boolean exists = courseService.removeStudent(courseId, studentId);
        if (!exists) throw new GlobalException(Status.REMOVE_STUDENT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/list/teacher/{teacherId}")
    public Result<List<UserVo>> getCourseTeacherList(@PathVariable Long teacherId) {
        return Result.ok(Status.SUCCESS, courseService.getCourseTeacherList(teacherId));
    }

    @GetMapping("/list/student/{studentId}")    
    public Result<List<UserVo>> getCourseStudentList(@PathVariable Long studentId) {
        return Result.ok(Status.SUCCESS, courseService.getCourseStudentList(studentId));
    }
    
    @GetMapping("/list/assistant/{assistantId}")
    public Result<List<UserVo>> getCourseAssistantList(@PathVariable Long assistantId) {
        return Result.ok(Status.SUCCESS, courseService.getCourseAssistantList(assistantId));
    }
}
