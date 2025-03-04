package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TCommunityArticle;
import com.witdata.common.base.mapper.CommunityArticleBaseMapper;
import com.witdata.common.base.service.CommunityArticleBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区文章表 服务层实现。
 *
 * @author admin
 * @since 2025-03-03
 */
@Service
public class CommunityArticleBaseServiceImpl extends ServiceImpl<CommunityArticleBaseMapper, TCommunityArticle> implements CommunityArticleBaseService {

}
