package com.witdata.common.domain.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.*;

/**
 * @author LiuQi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class ArticleListWithLikeAndCommentCountVo {

    @JsonSerialize(using = ToStringSerializer.class)
    private Long id;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long tagId;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long communityId;

    private String content;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long authorId;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long likeCount;

    @JsonSerialize(using = ToStringSerializer.class)
    private Long commentCount;

    private boolean isLiked;
}
