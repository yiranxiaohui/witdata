package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TCodeContent;
import com.witdata.mysql.base.mapper.CodeContentBaseMapper;
import com.witdata.mysql.base.service.CodeContentBaseService;
import org.springframework.stereotype.Service;

/**
 * 编码内容表 服务层实现。
 *
 * @author admin
 * @since 2025-03-13
 */
@Service
public class CodeContentBaseServiceImpl extends ServiceImpl<CodeContentBaseMapper, TCodeContent> implements CodeContentBaseService {

}
