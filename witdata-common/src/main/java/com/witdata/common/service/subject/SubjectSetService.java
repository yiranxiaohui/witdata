package com.witdata.common.service.subject;

import com.witdata.common.domain.dto.SubjectSetDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface SubjectSetService {
    List<SubjectSetDto> getSubjectSetList();

    void createSubjectSet(String name, MultipartFile avatar);
}
