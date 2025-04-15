package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TArticleComment;
import com.witdata.mysql.base.mapper.ArticleCommentBaseMapper;
import com.witdata.mysql.base.service.ArticleCommentBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章评论表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class ArticleCommentBaseServiceImpl extends ServiceImpl<ArticleCommentBaseMapper, TArticleComment> implements ArticleCommentBaseService {

}
