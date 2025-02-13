package com.witdata.common.base.service;

import com.mybatisflex.core.service.IService;
import com.witdata.common.domain.entity.TUser;

import java.util.List;

/**
 * 用户表 服务层。
 *
 * @author admin
 * @since 2025-02-06
 */
public interface UserBaseService extends IService<TUser> {
    List<TUser> getUserListBySleep();
}
