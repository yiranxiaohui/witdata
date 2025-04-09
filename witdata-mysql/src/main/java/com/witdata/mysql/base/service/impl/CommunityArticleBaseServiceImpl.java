package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommunityArticle;
import com.witdata.mysql.base.mapper.CommunityArticleBaseMapper;
import com.witdata.mysql.base.service.CommunityArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区文章表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class CommunityArticleBaseServiceImpl extends ServiceImpl<CommunityArticleBaseMapper, TCommunityArticle> implements CommunityArticleBaseService {

}
