package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TUserDocker;
import com.witdata.common.base.mapper.UserDockerBaseMapper;
import com.witdata.common.base.service.UserDockerBaseService;
import org.springframework.stereotype.Service;

/**
 * 用户Docker表 服务层实现。
 *
 * @author admin
 * @since 2024-12-30
 */
@Service
public class UserDockerBaseServiceImpl extends ServiceImpl<UserDockerBaseMapper, TUserDocker> implements UserDockerBaseService {

}
