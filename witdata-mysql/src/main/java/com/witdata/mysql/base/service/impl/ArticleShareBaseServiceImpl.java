package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TArticleShare;
import com.witdata.mysql.base.mapper.ArticleShareBaseMapper;
import com.witdata.mysql.base.service.ArticleShareBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章转发表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class ArticleShareBaseServiceImpl extends ServiceImpl<ArticleShareBaseMapper, TArticleShare> implements ArticleShareBaseService {

}
