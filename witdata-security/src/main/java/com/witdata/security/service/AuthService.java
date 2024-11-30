package com.witdata.security.service;

import com.witdata.common.domain.req.LoginRequest;
import com.witdata.common.domain.req.RegisterRequest;

public interface AuthService {

    void login(LoginRequest loginRequest);

    void register(RegisterRequest registerRequest);
}
