package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TArticleSubComment;
import com.witdata.mysql.base.mapper.ArticleSubCommentBaseMapper;
import com.witdata.mysql.base.service.ArticleSubCommentBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章二级评论表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class ArticleSubCommentBaseServiceImpl extends ServiceImpl<ArticleSubCommentBaseMapper, TArticleSubComment> implements ArticleSubCommentBaseService {

}
