package com.witdata.common.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;

    private String nickname;

    private String username;

    private String password;

    private String email;

    private String phone;

    private String avatar;

    private Integer deleted;

    private Integer status;
}
