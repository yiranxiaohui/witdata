package com.witdata.mysql.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 学情分析表 实体类。
 *
 * @author admin
 * @since 2025-04-20
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("user_learning_session")
public class TUserLearningSession implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    private Long userId;

    private Long starttime;

    private Long totaltime;

    private Long lastactivitytime;

    private String status;

    private String username;

}
