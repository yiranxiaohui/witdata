package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TCommunityMember;
import com.witdata.common.base.mapper.CommunityMemberBaseMapper;
import com.witdata.common.base.service.CommunityMemberBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区成员表 服务层实现。
 *
 * @author admin
 * @since 2025-02-25
 */
@Service
public class CommunityMemberBaseServiceImpl extends ServiceImpl<CommunityMemberBaseMapper, TCommunityMember> implements CommunityMemberBaseService {

}
