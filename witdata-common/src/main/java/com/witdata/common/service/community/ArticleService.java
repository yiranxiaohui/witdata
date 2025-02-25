package com.witdata.common.service.community;

import com.witdata.common.domain.dto.ArticleDto;

import java.util.List;

public interface ArticleService {
    List<ArticleDto> getArticleList(Long communityId);

    List<ArticleDto> getArticleListByTagId(Long communityId, Long tagId);
}
