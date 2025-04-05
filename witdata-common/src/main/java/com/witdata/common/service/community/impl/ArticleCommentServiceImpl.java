package com.witdata.common.service.community.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.ArticleCommentDto;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.ArticleCommentMapper;
import com.witdata.common.service.community.ArticleCommentService;
import com.witdata.common.util.IdUtils;
import com.witdata.mysql.base.service.ArticleCommentBaseService;
import com.witdata.mysql.domain.entity.TArticleComment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * @author LiuQi
 */
@Service
@RequiredArgsConstructor
public class ArticleCommentServiceImpl implements ArticleCommentService {
    private final ArticleCommentBaseService articleCommentBaseService;
    private final IdUtils idUtils;

    /**
     * 获取文章评论列表
     */
    @Override
    public List<ArticleCommentDto> getArticleCommentList(Long articleId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("article_id", articleId);
        queryWrapper.orderBy("created", false);
        List<TArticleComment> tArticleCommentList = articleCommentBaseService.list(queryWrapper);
        return ArticleCommentMapper.INSTANCE.toArticleCommentDtoList(tArticleCommentList);
    }

    /**
     * 发表文章评论
     */
    @Override
    public void publishArticleComment(ArticleCommentDto articleCommentDto) {
        articleCommentDto.setId(IdUtils.createId());
        articleCommentDto.setUserId(idUtils.getUserIdByRequest());
        articleCommentDto.setCreated(LocalDateTime.now());
        TArticleComment tArticleComment = ArticleCommentMapper.INSTANCE.toTArticleComment(articleCommentDto);
        articleCommentBaseService.save(tArticleComment);
    }

    /**
     * 删除文章评论
     */
    @Override
    public void deleteArticleComment(Long commentId) {
        Long userId = idUtils.getUserIdByRequest();
        if (!articleCommentBaseService.exists(new QueryWrapper().eq("id", commentId).eq("user_id", userId))) {
            throw new GlobalException(Status.DELETEERROR);
        }
        boolean remove = articleCommentBaseService.remove(new QueryWrapper().eq("id", commentId));
        if (!remove) throw new GlobalException(Status.DELETEERROR);
    }
}
