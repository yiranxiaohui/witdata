package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommunity;
import com.witdata.mysql.base.mapper.CommunityBaseMapper;
import com.witdata.mysql.base.service.CommunityBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区表 服务层实现。
 *
 * @author admin
 * @since 2025-03-14
 */
@Service
public class CommunityBaseServiceImpl extends ServiceImpl<CommunityBaseMapper, TCommunity> implements CommunityBaseService {

}
