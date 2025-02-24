package com.witdata.common.service.community.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.CommunityMemberBaseService;
import com.witdata.common.service.community.MemberService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {
    private final CommunityMemberBaseService communityMemberBaseService;
    private final IdUtils idUtils;

    @Override
    public long getState(Long id) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", id);
        return communityMemberBaseService.count(queryWrapper);
    }

    @Override
    public boolean checkWhetherToJoin(Long id) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("community_id", id);
        queryWrapper.eq("user_id", idUtils.getUserIdByRequest());
        return communityMemberBaseService.exists(queryWrapper);
    }
}
