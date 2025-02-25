package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TTag;
import com.witdata.common.base.mapper.TagBaseMapper;
import com.witdata.common.base.service.TagBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author admin
 * @since 2025-02-24
 */
@Service
public class TagBaseServiceImpl extends ServiceImpl<TagBaseMapper, TTag> implements TagBaseService {

}
