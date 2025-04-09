package com.witdata.mysql.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.sql.Timestamp;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 课程成员表 实体类。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_course_members")
public class TCourseMembers implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 课程成员ID
     */
    @Id(keyType = KeyType.Auto)
    private Long id;

    /**
     * 课程ID
     */
    private Long courseId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 角色：教师0，助教1，学生2
     */
    private Integer role;

    /**
     * 加入时间
     */
    private Timestamp joinTime;

    /**
     * 状态：未启用0，已启用1
     */
    private Boolean status;

}
