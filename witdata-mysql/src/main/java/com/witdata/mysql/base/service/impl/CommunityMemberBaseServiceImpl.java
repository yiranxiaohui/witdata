package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommunityMember;
import com.witdata.mysql.base.mapper.CommunityMemberBaseMapper;
import com.witdata.mysql.base.service.CommunityMemberBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区成员表 服务层实现。
 *
 * @author admin
 * @since 2025-05-09
 */
@Service
public class CommunityMemberBaseServiceImpl extends ServiceImpl<CommunityMemberBaseMapper, TCommunityMember> implements CommunityMemberBaseService {

}
