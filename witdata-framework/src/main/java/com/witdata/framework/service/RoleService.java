package com.witdata.framework.service;

import com.witdata.common.domain.dto.RoleDto;
import com.witdata.common.domain.dto.RolePermDto;

import java.util.List;
import java.util.Set;

public interface RoleService {

    List<String> getRoleCodeListByUserId(Long userId);

    List<Long> getRoleIdListByUserId(Long userId);

    Set<String> getRoleCodeSetByUserId(Long userId);

    void addPerm(RolePermDto rolePerm);

    void saveRole(RoleDto roleDto);

    List<RoleDto> getRoleList();
}
