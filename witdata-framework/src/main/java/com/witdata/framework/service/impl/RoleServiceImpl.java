package com.witdata.framework.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.RoleBaseService;
import com.witdata.common.base.service.RolePermBaseService;
import com.witdata.common.base.service.UserRoleBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.RoleDto;
import com.witdata.common.domain.dto.RolePermDto;
import com.witdata.common.domain.entity.TRole;
import com.witdata.common.domain.entity.TRolePerm;
import com.witdata.common.domain.entity.TUserRole;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.SnowflakeUtils;
import com.witdata.framework.mapper.RoleMapper;
import com.witdata.framework.service.PermService;
import com.witdata.framework.service.RoleService;
import com.witdata.framework.utils.IdUtls;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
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
    private final IdUtls idUtls;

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
    public void addPerm(RolePermDto rolePerm) {
        rolePermBaseService.save(TRolePerm.builder()
                .id(snowflakeUtils.nextId())
                .roleId(rolePerm.getRoleId())
                .permId(rolePerm.getPermId())
                .build());
    }

    @Override
    public void saveRole(RoleDto roleDto) {
        if (ObjectUtils.isEmpty(roleDto) || ObjectUtils.isEmpty(roleDto.getCode()) || ObjectUtils.isEmpty(roleDto.getName()))
            throw new GlobalException(Status.PARAMERROR);
        boolean exists = roleBaseService.exists(new QueryWrapper().eq("code", roleDto.getCode()));
        if (exists) throw new GlobalException(Status.ROLEALREADYEXISTS);
        long id = snowflakeUtils.nextId();
        TRole tRole = RoleMapper.INSTANCE.toTRole(roleDto);
        tRole.setId(id);
        tRole.setCreateTime(LocalDateTime.now());
        tRole.setCreateBy(idUtls.getIdByRequest());
        boolean save = roleBaseService.save(tRole);
        if (!save) throw new GlobalException(Status.ROLESAVEERROR);
    }

    public List<TRole> getRoleListByUserId(Long userId) {
        List<TUserRole> userRoleList = userRoleBaseService.list(new QueryWrapper().eq("user_id", userId));
        if (CollectionUtils.isEmpty(userRoleList)) return new ArrayList<>();
        List<TRole> tRoleList = roleBaseService.listByIds(userRoleList.stream().map(TUserRole::getRoleId).toList());
        if (CollectionUtils.isEmpty(tRoleList)) return new ArrayList<>();
        return tRoleList;
    }


}
