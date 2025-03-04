package com.witdata.common.service.subject.impl;

import com.witdata.common.base.service.SubjectSetBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.SubjectSetDto;
import com.witdata.common.domain.entity.TSubjectSet;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.SubjectMapper;
import com.witdata.common.service.subject.SubjectSetService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubjectSetServiceImpl implements SubjectSetService {
    private final SubjectSetBaseService subjectSetBaseService;

    @Override
    public List<SubjectSetDto> getSubjectSetList() {
        List<TSubjectSet> tSubjectSetList = subjectSetBaseService.list();
        return SubjectMapper.INSTANCE.toSubjectSetDtoList(tSubjectSetList);
    }

    @Override
    public void addSubjectSet(SubjectSetDto subjectDto) {
        TSubjectSet tSubjectSet = SubjectMapper.INSTANCE.toTSubjectSet(subjectDto);
        boolean save = subjectSetBaseService.save(tSubjectSet);
        if (!save) throw new GlobalException(Status.SAVEERROR);
    }
}
