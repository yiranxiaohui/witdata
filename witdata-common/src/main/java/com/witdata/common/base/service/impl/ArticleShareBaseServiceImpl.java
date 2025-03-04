package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TArticleShare;
import com.witdata.common.base.mapper.ArticleShareBaseMapper;
import com.witdata.common.base.service.ArticleShareBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章转发表 服务层实现。
 *
 * @author admin
 * @since 2025-03-03
 */
@Service
public class ArticleShareBaseServiceImpl extends ServiceImpl<ArticleShareBaseMapper, TArticleShare> implements ArticleShareBaseService {

}
