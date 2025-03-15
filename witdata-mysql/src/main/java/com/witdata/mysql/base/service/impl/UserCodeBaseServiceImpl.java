package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TUserCode;
import com.witdata.mysql.base.mapper.UserCodeBaseMapper;
import com.witdata.mysql.base.service.UserCodeBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户编码表 服务层实现。
 *
 * @author admin
 * @since 2025-03-14
 */
@Service
public class UserCodeBaseServiceImpl extends ServiceImpl<UserCodeBaseMapper, TUserCode> implements UserCodeBaseService {

}
