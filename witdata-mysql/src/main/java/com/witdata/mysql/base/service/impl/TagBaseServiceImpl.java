package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TTag;
import com.witdata.mysql.base.mapper.TagBaseMapper;
import com.witdata.mysql.base.service.TagBaseService;
import org.springframework.stereotype.Service;

/**
 * 标签表 服务层实现。
 *
 * @author Admin
 * @since 2025-04-15
 */
@Service
public class TagBaseServiceImpl extends ServiceImpl<TagBaseMapper, TTag> implements TagBaseService {

}
