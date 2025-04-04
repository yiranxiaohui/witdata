package com.witdata.mysql.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @description user_learning_session
 * @author zhengkai.blog.csdn.net
 * @date 2025-03-31
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLearningSession implements Serializable {

    private Integer userId;
    private Long startTime;
    private Long endTime;
    private Long totalTime;
    private Long lastActivityTime;
    private String status;
    private String username;
}