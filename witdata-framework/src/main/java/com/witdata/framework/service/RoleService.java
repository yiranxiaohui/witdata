package com.witdata.framework.service;

import com.witdata.common.domain.entity.TRole;

import java.util.List;
import java.util.Set;

public interface RoleService {

    List<String> getRoleCodeListByUserId(Long userId);

    List<Long> getRoleIdListByUserId(Long userId);

    Set<String> getRoleCodeSetByUserId(Long userId);


}
