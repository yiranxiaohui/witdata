package com.witdata.framework.service;

import java.util.List;
import java.util.Set;

public interface PermService {

    List<String> getPermCodeListByUserId(Long userId);

    List<String> getPermListByRoleIdList(List<Long> roleIdList);

    Set<String> getPermCodeSetByUserId(Long userId);

}
