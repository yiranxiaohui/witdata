package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

/**
 * @author LiuQi
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ArticleCommentListDto {
    List<ArticleCommentDto> articleCommentDtoList;
    List<ArticleSubCommentDto> articleSubCommentDtoList;
}
