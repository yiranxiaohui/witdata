package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TCommunityTag;
import com.witdata.common.base.mapper.CommunityTagBaseMapper;
import com.witdata.common.base.service.CommunityTagBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区标签表 服务层实现。
 *
 * @author admin
 * @since 2025-02-25
 */
@Service
public class CommunityTagBaseServiceImpl extends ServiceImpl<CommunityTagBaseMapper, TCommunityTag> implements CommunityTagBaseService {

}
