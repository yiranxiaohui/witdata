package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TCodeContent;
import com.witdata.common.base.mapper.CodeContentBaseMapper;
import com.witdata.common.base.service.CodeContentBaseService;
import org.springframework.stereotype.Service;

/**
 * 编码内容表 服务层实现。
 *
 * @author admin
 * @since 2025-02-21
 */
@Service
public class CodeContentBaseServiceImpl extends ServiceImpl<CodeContentBaseMapper, TCodeContent> implements CodeContentBaseService {

}
