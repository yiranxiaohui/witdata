package com.witdata.common.service.subject;

import com.witdata.common.domain.dto.SubjectDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SubjectService {
    List<SubjectDto> getSubjectList();

    void createSubject(String name, MultipartFile avatar);

    SubjectDto getSubjectInfo();

    SubjectDto getSubjectInfoById(Long id);

    void removeSubject(Long id);
}
