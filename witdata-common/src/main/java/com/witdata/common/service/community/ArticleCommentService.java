package com.witdata.common.service.community;

import com.witdata.common.domain.dto.ArticleCommentDto;
import com.witdata.common.domain.dto.ArticleCommentListDto;
import com.witdata.common.domain.dto.ArticleSubCommentDto;

import java.util.List;

/**
 * @author LiuQi
 */
public interface ArticleCommentService {
    ArticleCommentListDto getArticleCommentList(Long articleId);

    void publishArticleComment(ArticleCommentDto articleCommentDto);

    void deleteArticleComment(Long commentId);

    void publishSecondArticleComment(ArticleSubCommentDto articleSubCommentDto);

    void deleteSecondArticleComment(Long commentId);

}
