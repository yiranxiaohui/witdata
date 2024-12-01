package com.witdata.controller.user;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.dto.RolePermDto;
import com.witdata.framework.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth/role")
public class RoleController {

    public final RoleService roleService;

    @PostMapping("/perm/add")
    public Result<String> addPerm(@RequestBody RolePermDto rolePerm) {
        roleService.addPermById(rolePerm);
        return Result.ok();
    }

}
