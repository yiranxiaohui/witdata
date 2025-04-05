package com.witdata.common.service.community.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.ArticleDto;
import com.witdata.common.domain.vo.ArticleListWithLikeAndCommentCountVo;
import com.witdata.common.exception.GlobalException;
import com.witdata.mysql.base.service.ArticleCommentBaseService;
import com.witdata.mysql.base.service.ArticleLikeBaseService;
import com.witdata.mysql.base.service.CommunityArticleBaseService;
import com.witdata.mysql.domain.entity.TCommunityArticle;
import com.witdata.common.domain.vo.ArticleVo;
import com.witdata.common.mapper.CommunityMapper;
import com.witdata.common.service.UserService;
import com.witdata.common.service.community.ArticleService;
import com.witdata.common.service.community.CommunityService;
import com.witdata.common.service.system.TagService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleServiceImpl implements ArticleService {
    private final CommunityArticleBaseService communityArticleBaseService;
    private final ArticleLikeBaseService articleLikeBaseService;
    private final ArticleCommentBaseService articleCommentBaseService;
    private final TagService tagService;
    private final CommunityService communityService;
    private final UserService userService;
    private final IdUtils idUtils;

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

    @Transactional
    @Override
    public void deleteArticle(Long articleId) {
        Long userId = idUtils.getUserIdByRequest();
        QueryWrapper queryWrapper = new QueryWrapper().eq("id", articleId).eq("author_id", userId);
        if (!communityArticleBaseService.exists(queryWrapper)) {
            throw new GlobalException(Status.DELETEERROR);
        }
        boolean remove = communityArticleBaseService.remove(queryWrapper);
        if (!remove) throw new GlobalException(Status.DELETEERROR);
        articleLikeBaseService.remove(new QueryWrapper().eq("article_id", articleId));
    }

    @Override
    public List<ArticleListWithLikeAndCommentCountVo> getArticleListWithLikeAndCommentCount(Long communityId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", communityId);
        List<TCommunityArticle> tCommunityArticleList = communityArticleBaseService.list(queryWrapper);
        List<ArticleListWithLikeAndCommentCountVo> articleVoList = new ArrayList<>();
        Long userId = idUtils.getUserIdByRequest();
        for (TCommunityArticle tCommunityArticle : tCommunityArticleList) {
            long likeCount = articleLikeBaseService.count(new QueryWrapper().eq("article_id", tCommunityArticle.getId()));
            long commentCount = articleCommentBaseService.count(new QueryWrapper().eq("article_id", tCommunityArticle.getId()));
            boolean isLiked = articleLikeBaseService.exists(new QueryWrapper().eq("article_id", tCommunityArticle.getId()).eq("user_id", userId));
            ArticleListWithLikeAndCommentCountVo articleListVo = ArticleListWithLikeAndCommentCountVo.builder()
                    .id(tCommunityArticle.getId())
                    .tagId(tCommunityArticle.getTagId())
                    .communityId(tCommunityArticle.getCommunityId())
                    .content(tCommunityArticle.getContent())
                    .authorId(tCommunityArticle.getAuthorId())
                    .likeCount(likeCount)
                    .commentCount(commentCount)
                    .isLiked(isLiked)
                    .build();
            articleVoList.add(articleListVo);
        }
        return articleVoList;
    }
}
