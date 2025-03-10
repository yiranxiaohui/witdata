package com.witdata.common.service.subject.impl;

import com.witdata.common.base.service.SubjectSetBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.SubjectSetDto;
import com.witdata.common.domain.entity.TSubjectSet;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.mapper.SubjectMapper;
import com.witdata.common.service.FileService;
import com.witdata.common.service.subject.SubjectSetService;
import com.witdata.common.util.IdUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class SubjectSetServiceImpl implements SubjectSetService {
    private final SubjectSetBaseService subjectSetBaseService;
    private final FileService fileService;
    private final IdUtils idUtils;

    @Override
    public List<SubjectSetDto> getSubjectSetList() {
        List<TSubjectSet> tSubjectSetList = subjectSetBaseService.list();
        return SubjectMapper.INSTANCE.toSubjectSetDtoList(tSubjectSetList);
    }

    @Override
    @Transactional
    public void createSubjectSet(String name, MultipartFile avatar) {
        Long id = IdUtils.createId();
        String url = fileService.uploadFile(avatar, "/subject/set/" + id);
        TSubjectSet tSubjectSet = TSubjectSet.builder()
                .id(id)
                .name(name)
                .avatar(url)
                .creator(idUtils.getUserIdByRequest())
                .created(LocalDateTime.now())
                .updated(LocalDateTime.now())
                .build();
        boolean save = subjectSetBaseService.save(tSubjectSet);
        if (!save) throw new GlobalException(Status.SAVEERROR);
    }
}
