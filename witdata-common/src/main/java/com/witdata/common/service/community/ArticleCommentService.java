package com.witdata.common.service.community;

import com.witdata.common.domain.dto.ArticleCommentDto;

import java.util.List;

/**
 * @author LiuQi
 */
public interface ArticleCommentService {
    List<ArticleCommentDto> getArticleCommentList(Long articleId);

    void publishArticleComment(ArticleCommentDto articleCommentDto);

    void deleteArticleComment(Long commentId);
}
