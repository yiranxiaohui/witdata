package com.witdata.common.service.community.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.CommunityArticleBaseService;
import com.witdata.common.domain.dto.ArticleDto;
import com.witdata.common.domain.entity.TCommunityArticle;
import com.witdata.common.domain.vo.ArticleVo;
import com.witdata.common.mapper.CommunityMapper;
import com.witdata.common.service.UserService;
import com.witdata.common.service.community.ArticleService;
import com.witdata.common.service.community.CommunityService;
import com.witdata.common.service.system.TagService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final CommunityArticleBaseService communityArticleBaseService;
    private final TagService tagService;
    private final CommunityService communityService;
    private final UserService userService;

    @Override
    public List<ArticleDto> getArticleList(Long communityId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", communityId);
        tagService.getTagListByType("community");
        List<TCommunityArticle> tCommunityArticleList = communityArticleBaseService.list(queryWrapper);
        return CommunityMapper.INSTANCE.toArticleDtoList(tCommunityArticleList);
    }

    @Override
    public List<ArticleVo> getArticleListByTagId(Long communityId, Long tagId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", communityId);
        queryWrapper.eq("tag_id", tagId);
        List<ArticleVo> articleVoList = new ArrayList<>();
        List<TCommunityArticle> tCommunityArticleList = communityArticleBaseService.list(queryWrapper);
        if (!ObjectUtils.isEmpty(tCommunityArticleList)) {
            tCommunityArticleList.forEach(article -> {
                ArticleVo articleVo = ArticleVo.builder()
                        .id(article.getId())
                        .content(article.getContent())
                        .tag(tagService.getTagById(article.getTagId()))
                        .community(communityService.getCommunityById(article.getCommunityId()))
                        .user(userService.getUserVoById(article.getAuthorId()))
                        .build();
                articleVoList.add(articleVo);
            });
        }
        return articleVoList;
    }

    @Override
    public void publishArticle(ArticleDto articleDto) {
        TCommunityArticle tCommunityArticle = CommunityMapper.INSTANCE.toTCommunityArticle(articleDto);
        tCommunityArticle.setId(IdUtils.createId());
        tCommunityArticle.setUpdated(LocalDateTime.now());
        tCommunityArticle.setCreated(LocalDateTime.now());
        communityArticleBaseService.save(tCommunityArticle);
    }
}
