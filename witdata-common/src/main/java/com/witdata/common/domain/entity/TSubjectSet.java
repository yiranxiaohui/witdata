package com.witdata.common.domain.entity;

import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.Table;
import java.io.Serializable;
import java.time.LocalDateTime;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 题目集表 实体类。
 *
 * @author admin
 * @since 2025-03-10
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_subject_set")
public class TSubjectSet implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 题目集ID
     */
    @Id
    private Long id;

    /**
     * 父题目集ID
     */
    private Long parentId;

    /**
     * 题目集名
     */
    private String name;

    /**
     * 题目集图片
     */
    private String avatar;

    /**
     * 创建者
     */
    private Long creator;

    /**
     * 创建时间
     */
    private LocalDateTime created;

    /**
     * 更新时间
     */
    private LocalDateTime updated;

}
