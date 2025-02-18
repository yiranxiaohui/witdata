package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserCode;
import com.witdata.common.base.mapper.UserCodeBaseMapper;
import com.witdata.common.base.service.UserCodeBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户编码表 服务层实现。
 *
 * @author admin
 * @since 2025-02-18
 */
@Service
public class UserCodeBaseServiceImpl extends ServiceImpl<UserCodeBaseMapper, TUserCode> implements UserCodeBaseService {

}
