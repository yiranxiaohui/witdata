package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TArticleComment;
import com.witdata.common.base.mapper.ArticleCommentBaseMapper;
import com.witdata.common.base.service.ArticleCommentBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章评论表 服务层实现。
 *
 * @author admin
 * @since 2025-03-03
 */
@Service
public class ArticleCommentBaseServiceImpl extends ServiceImpl<ArticleCommentBaseMapper, TArticleComment> implements ArticleCommentBaseService {

}
