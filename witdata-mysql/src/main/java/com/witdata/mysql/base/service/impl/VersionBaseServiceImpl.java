package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TVersion;
import com.witdata.mysql.base.mapper.VersionBaseMapper;
import com.witdata.mysql.base.service.VersionBaseService;
import org.springframework.stereotype.Service;

/**
 * 应用版本表 服务层实现。
 *
 * @author admin
 * @since 2025-04-20
 */
@Service
public class VersionBaseServiceImpl extends ServiceImpl<VersionBaseMapper, TVersion> implements VersionBaseService {

}
