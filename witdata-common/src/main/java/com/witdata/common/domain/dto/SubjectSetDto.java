package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SubjectSetDto {
    /**
     * 题目集ID
     */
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
    private String url;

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
