package com.witdata.controller.studyInfo;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/students")
public class StudentController {

    private final RedisTemplate<String, String> redisTemplate;

    @GetMapping("/findInfo")
    public ResponseEntity<byte[]> findInfo() {
        String name = redisTemplate.opsForValue().get("userName");
        String time = redisTemplate.opsForValue().get(name + new Date().getDay());

        // 获取当前时间
        LocalDateTime now = LocalDateTime.now();

        // 确保 Redis 中的时间格式正确
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try {
            // 从 Redis 中解析时间
            LocalDateTime redisTime = LocalDateTime.parse(time, formatter);

            // 计算时间差
            Duration duration = Duration.between(redisTime, now);

            // 获取时间差的各个部分
            long minutes = duration.toMinutes();
            String grade;

            if (minutes >= 60) {
                grade = "优秀";
            } else if (minutes >= 30) {
                grade = "良好";
            } else if (minutes >= 0) {
                grade = "及格";
            } else {
                grade = "不合格";
            }

            // 调用下载文件的方法并返回 CSV 内容
            return downloadInfoToCSV(name, minutes, grade);
        } catch (Exception e) {
            System.err.println("时间解析错误: " + e.getMessage());
            return ResponseEntity.badRequest().body(null); // 返回错误响应
        }
    }

    private ResponseEntity<byte[]> downloadInfoToCSV(String name, long minutes, String grade) {
        StringBuilder csvBuilder = new StringBuilder();
        csvBuilder.append("用户名,时间差(分钟),等级\n"); // CSV 表头
        csvBuilder.append(name).append(",").append(minutes).append(",").append(grade).append("\n"); // 数据行

        // 将内容转换为字节数组
        byte[] content = csvBuilder.toString().getBytes();

        // 设置响应头并返回 CSV 内容
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=\"student_info.csv\"")
                .body(content);
    }
}