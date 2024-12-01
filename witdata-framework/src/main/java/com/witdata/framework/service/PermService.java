package com.witdata.framework.service;

import com.witdata.common.domain.dto.PermDto;
import com.witdata.common.domain.entity.TPerm;

import java.util.List;
import java.util.Set;

public interface PermService {

    List<String> getPermCodeListByUserId(Long userId);

    List<String> getPermListByRoleIdList(List<Long> roleIdList);

    Set<String> getPermCodeSetByUserId(Long userId);

    void savePerm(PermDto perm);
}
