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
 * 文章二级评论表 实体类。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("t_article_sub_comment")
public class TArticleSubComment implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 二级评论ID
     */
    @Id
    private Long id;

    /**
     * 父评论ID，关联t_article_comment.id
     */
    private Long parentCommentId;

    /**
     * 文章ID
     */
    private Long articleId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 评论内容
     */
    private String content;

    /**
     * 创建时间
     */
    private LocalDateTime created;

}
