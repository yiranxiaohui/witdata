package com.witdata.common.service.community;

import com.witdata.common.domain.dto.ArticleLikeDto;

import java.util.List;

/**
 * @author LiuQi
 */
public interface ArticleLikeService {
    void likeArticle(Long articleId);

    void unlikeArticle(Long articleId);

    List<ArticleLikeDto> getArticleLikeList();
}
