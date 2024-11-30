package com.witdata.security.service;


import com.witdata.security.domain.LoginUser;

public interface LoginUserService {

    /**
     * 根据用户名，获取登录用户信息
     * @param username
     * @return
     */
    LoginUser getLoginUserByUsername(String username);

}
