package com.witdata.controller.student;

import com.witdata.mysql.base.service.UserLearningSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/learning")
public class LearningController {

    private final UserLearningSessionService userLearningSessionService;

    @GetMapping
    public ResponseEntity<String> receiveHeartbeat(@RequestParam("username") String username) {
        userLearningSessionService.updateUserActivity(username);  // 更新用户活跃时间
        return ResponseEntity.ok("Heartbeat received for user: " + username);
    }
}
