package com.witdata.mysql.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * SQL语句检查表 实体类。
 *
 * @author admin
 * @since 2025-05-09
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_sql_check")
public class TSqlCheck implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @Id
    private Long id;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 提单ID
     */
    private Long subjectId;

    /**
     * 题目ID
     */
    private Long questionId;

    /**
     * SQL内容
     */
    private String content;

    /**
     * 重复度
     */
    private Float multiplicity;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
