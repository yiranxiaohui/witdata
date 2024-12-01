package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.RoleBaseService;
import com.witdata.common.base.service.RolePermBaseService;
import com.witdata.common.base.service.UserRoleBaseService;
import com.witdata.common.base.service.impl.RolePermBaseServiceImpl;
import com.witdata.common.domain.dto.RolePermDto;
import com.witdata.common.domain.entity.TRole;
import com.witdata.common.domain.entity.TRolePerm;
import com.witdata.common.domain.entity.TUserRole;
import com.witdata.common.util.SnowflakeUtils;
import com.witdata.framework.service.PermService;
import com.witdata.framework.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleBaseService roleBaseService;
    private final UserRoleBaseService userRoleBaseService;
    private final RolePermBaseService rolePermBaseService;
    private final SnowflakeUtils snowflakeUtils;
    private final PermService permService;

    @Override
    public List<String> getRoleCodeListByUserId(Long userId) {
        List<TRole> tRoleList = getRoleListByUserId(userId);
        return tRoleList.stream().map(TRole::getCode).toList();
    }

    @Override
    public List<Long> getRoleIdListByUserId(Long userId) {
        List<TRole> tRoleList = getRoleListByUserId(userId);
        return tRoleList.stream().map(TRole::getId).toList();
    }

    @Override
    public Set<String> getRoleCodeSetByUserId(Long userId) {
        List<String> roleCodeList = getRoleCodeListByUserId(userId);
        return new HashSet<>(roleCodeList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addPermById(RolePermDto rolePerm) {
        long permId = snowflakeUtils.nextId();
        rolePermBaseService.save(TRolePerm.builder()
                .roleId(rolePerm.role.getId())
                .permId(permId)
                .build());
        permService.savePerm(rolePerm.perm);
    }

    public List<TRole> getRoleListByUserId(Long userId) {
        List<TUserRole> userRoleList = userRoleBaseService.list(new QueryWrapper().eq("user_id", userId));
        if (CollectionUtils.isEmpty(userRoleList)) return new ArrayList<>();
        List<TRole> tRoleList = roleBaseService.listByIds(userRoleList.stream().map(TUserRole::getRoleId).toList());
        if (CollectionUtils.isEmpty(tRoleList)) return new ArrayList<>();
        return tRoleList;
    }


}
