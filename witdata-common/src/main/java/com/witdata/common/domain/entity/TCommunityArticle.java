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
 * 社区文章表 实体类。
 *
 * @author admin
 * @since 2025-02-24
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_community_article")
public class TCommunityArticle implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 文章ID
     */
    @Id
    private Long id;

    /**
     * 社区ID
     */
    private Long communityId;

    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 内容
     */
    private String content;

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
