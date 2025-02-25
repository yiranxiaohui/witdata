package com.witdata.common.service.community.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.CommunityArticleBaseService;
import com.witdata.common.domain.dto.ArticleDto;
import com.witdata.common.domain.entity.TCommunityArticle;
import com.witdata.common.mapper.CommunityMapper;
import com.witdata.common.service.community.ArticleService;
import com.witdata.common.service.system.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final CommunityArticleBaseService communityArticleBaseService;
    private final TagService tagService;

    @Override
    public List<ArticleDto> getArticleList(Long communityId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", communityId);
        tagService.getTagListByType("community");
        List<TCommunityArticle> tCommunityArticleList = communityArticleBaseService.list(queryWrapper);
        return CommunityMapper.INSTANCE.toArticleDtoList(tCommunityArticleList);
    }

    @Override
    public List<ArticleDto> getArticleListByTagId(Long communityId, Long tagId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", communityId);
        queryWrapper.eq("tag_id", tagId);
        List<TCommunityArticle> tCommunityArticleList = communityArticleBaseService.list(queryWrapper);
        return CommunityMapper.INSTANCE.toArticleDtoList(tCommunityArticleList);
    }
}
