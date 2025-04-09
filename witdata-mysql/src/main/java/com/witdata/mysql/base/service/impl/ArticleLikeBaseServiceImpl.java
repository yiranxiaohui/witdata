package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TArticleLike;
import com.witdata.mysql.base.mapper.ArticleLikeBaseMapper;
import com.witdata.mysql.base.service.ArticleLikeBaseService;
import org.springframework.stereotype.Service;

/**
 * 文章喜欢表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class ArticleLikeBaseServiceImpl extends ServiceImpl<ArticleLikeBaseMapper, TArticleLike> implements ArticleLikeBaseService {

}
