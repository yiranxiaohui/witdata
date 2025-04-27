package com.witdata.mysql.base.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.witdata.mysql.domain.entity.TExerciseRecords;
import com.witdata.mysql.base.mapper.ExerciseRecordsBaseMapper;
import com.witdata.mysql.base.service.ExerciseRecordsBaseService;
import org.springframework.stereotype.Service;

/**
 * 做题记录表 服务层实现。
 *
 * @author admin
 * @since 2025-04-20
 */
@Service
public class ExerciseRecordsBaseServiceImpl extends ServiceImpl<ExerciseRecordsBaseMapper, TExerciseRecords> implements ExerciseRecordsBaseService {

}
