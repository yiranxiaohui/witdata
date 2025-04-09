package com.witdata.controller.course;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.vo.UserVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.service.course.CourseUsersService;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;


@RestController
@RequiredArgsConstructor
@RequestMapping("/classroom/course/users")
@Tag(name = "课程用户管理")
public class CourseUsersController {

    private final CourseUsersService courseUsersService;

    @GetMapping("/add/{courseId}/{teacherId}")
    public Result<String> addTeacher(@PathVariable Long courseId, @PathVariable Long teacherId) {
        Boolean exists = courseUsersService.addTeacher(courseId, teacherId);
        if (!exists) throw new GlobalException(Status.ADD_TEACHER_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/add/{courseId}/{studentId}")
    public Result<String> addStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Boolean exists = courseUsersService.addStudent(courseId, studentId);
        if (!exists) throw new GlobalException(Status.ADD_STUDENT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/add/{courseId}/{assistantId}")
    public Result<String> addAssistant(@PathVariable Long courseId, @PathVariable Long assistantId) {
        Boolean exists = courseUsersService.addAssistant(courseId, assistantId);
        if (!exists) throw new GlobalException(Status.ADD_ASSISTANT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/remove/{courseId}/{teacherId}")
    public Result<String> removeTeacher(@PathVariable Long courseId, @PathVariable Long teacherId) {
        Boolean exists = courseUsersService.removeTeacher(courseId, teacherId);
        if (!exists) throw new GlobalException(Status.REMOVE_TEACHER_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/remove/{courseId}/{studentId}")
    public Result<String> removeStudent(@PathVariable Long courseId, @PathVariable Long studentId) {
        Boolean exists = courseUsersService.removeStudent(courseId, studentId);
        if (!exists) throw new GlobalException(Status.REMOVE_STUDENT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/remove/{courseId}/{assistantId}")
    public Result<String> removeAssistant(@PathVariable Long courseId, @PathVariable Long assistantId) {
        Boolean exists = courseUsersService.removeAssistant(courseId, assistantId);
        if (!exists) throw new GlobalException(Status.REMOVE_ASSISTANT_FAILED);
        return Result.ok(Status.SUCCESS);
    }

    @GetMapping("/list/teacher/{teacherId}")
    public Result<List<UserVo>> getCourseTeacherList(@PathVariable Long teacherId) {
        return Result.ok(Status.SUCCESS, courseUsersService.getCourseTeacherList(teacherId));
    }

    @GetMapping("/list/student/{studentId}")    
    public Result<List<UserVo>> getCourseStudentList(@PathVariable Long studentId) {
        return Result.ok(Status.SUCCESS, courseUsersService.getCourseStudentList(studentId));
    }
    
    @GetMapping("/list/assistant/{assistantId}")
    public Result<List<UserVo>> getCourseAssistantList(@PathVariable Long assistantId) {
        return Result.ok(Status.SUCCESS, courseUsersService.getCourseAssistantList(assistantId));
    }
}
