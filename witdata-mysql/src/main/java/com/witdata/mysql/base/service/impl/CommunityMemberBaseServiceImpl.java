package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCommunityMember;
import com.witdata.mysql.base.mapper.CommunityMemberBaseMapper;
import com.witdata.mysql.base.service.CommunityMemberBaseService;
import org.springframework.stereotype.Service;

/**
 * 社区成员表 服务层实现。
 *
 * @author 20331
 * @since 2025-04-10
 */
@Service
public class CommunityMemberBaseServiceImpl extends ServiceImpl<CommunityMemberBaseMapper, TCommunityMember> implements CommunityMemberBaseService {

}
