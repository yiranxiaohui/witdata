package com.witdata.mysql.domain.entity;

import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *  实体类。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("user_learning_session")
public class TUserLearningSession implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long userId;

    private Long starttime;

    private Long endTime;

    private Long totaltime;

    private Long lastactivitytime;

    private String status;

    private String username;

}
