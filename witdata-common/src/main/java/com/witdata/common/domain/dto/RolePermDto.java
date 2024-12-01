package com.witdata.common.domain.dto;

import com.witdata.common.domain.entity.TRole;
import lombok.Builder;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Builder
public class RolePermDto {
    public TRole role;
    public PermDto perm;
}
