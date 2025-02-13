package com.witdata.common.base.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.base.mapper.UserBaseMapper;
import com.witdata.common.base.service.UserBaseService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户表 服务层实现。
 *
 * @author admin
 * @since 2025-02-06
 */
@Service
public class UserBaseServiceImpl extends ServiceImpl<UserBaseMapper, TUser> implements UserBaseService {

    @Override
    public List<TUser> getUserListBySleep() {
        return this.list();
    }

}
