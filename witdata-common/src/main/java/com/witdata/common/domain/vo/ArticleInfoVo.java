package com.witdata.common.domain.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import com.witdata.mysql.domain.entity.TArticleComment;
import com.witdata.mysql.domain.entity.TArticleSubComment;
import lombok.*;

import java.util.List;

/**
 * @author LiuQi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ArticleInfoVo {
    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long tagId;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long communityId;

    private String content;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long authorId;

    private List<ArticleCommentVo> comments;

    private List<ArticleSubCommentVo> secondComments;
}
