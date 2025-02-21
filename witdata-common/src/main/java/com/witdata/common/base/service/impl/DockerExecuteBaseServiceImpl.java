package com.witdata.common.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.common.domain.entity.TDockerExecute;
import com.witdata.common.base.mapper.DockerExecuteBaseMapper;
import com.witdata.common.base.service.DockerExecuteBaseService;
import org.springframework.stereotype.Service;

/**
 * Docker终端表 服务层实现。
 *
 * @author admin
 * @since 2025-02-21
 */
@Service
public class DockerExecuteBaseServiceImpl extends ServiceImpl<DockerExecuteBaseMapper, TDockerExecute> implements DockerExecuteBaseService {

}
