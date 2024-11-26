package com.witdata.security.service.impl;

import com.witdata.common.domain.req.LoginRequest;
import com.witdata.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;


    @Override
    public void login(LoginRequest loginRequest) {
        // 创建认证对象
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
        // 利用认证信息，执行认证操作
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
    }

}
