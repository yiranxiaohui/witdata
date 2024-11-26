package com.witdata.common.domain.req;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class LoginRequest {

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

}
