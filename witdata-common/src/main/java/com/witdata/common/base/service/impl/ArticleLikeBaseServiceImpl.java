package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TArticleLike;
import com.witdata.common.base.mapper.ArticleLikeBaseMapper;
import com.witdata.common.base.service.ArticleLikeBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章喜欢表 服务层实现。
 *
 * @author admin
 * @since 2025-03-10
 */
@Service
public class ArticleLikeBaseServiceImpl extends ServiceImpl<ArticleLikeBaseMapper, TArticleLike> implements ArticleLikeBaseService {

}
