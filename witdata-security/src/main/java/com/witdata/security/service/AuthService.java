package com.witdata.security.service;

import com.witdata.common.domain.req.LoginRequest;

public interface AuthService {

    void login(LoginRequest loginRequest);

}
