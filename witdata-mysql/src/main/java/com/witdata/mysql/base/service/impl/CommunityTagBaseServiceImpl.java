package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommunityTag;
import com.witdata.mysql.base.mapper.CommunityTagBaseMapper;
import com.witdata.mysql.base.service.CommunityTagBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区标签表 服务层实现。
 *
 * @author admin
 * @since 2025-03-14
 */
@Service
public class CommunityTagBaseServiceImpl extends ServiceImpl<CommunityTagBaseMapper, TCommunityTag> implements CommunityTagBaseService {

}
