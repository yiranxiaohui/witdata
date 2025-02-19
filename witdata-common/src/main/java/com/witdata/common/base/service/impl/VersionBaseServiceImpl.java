package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TVersion;
import com.witdata.common.base.mapper.VersionBaseMapper;
import com.witdata.common.base.service.VersionBaseService;
import org.springframework.stereotype.Service;

/**
 * 应用版本表 服务层实现。
 *
 * @author admin
 * @since 2025-02-19
 */
@Service
public class VersionBaseServiceImpl extends ServiceImpl<VersionBaseMapper, TVersion> implements VersionBaseService {

}
