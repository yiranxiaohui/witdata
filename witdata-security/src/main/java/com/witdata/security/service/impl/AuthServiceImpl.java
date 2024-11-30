package com.witdata.security.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.witdata.common.base.service.UserBaseService;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.entity.TUser;
import com.witdata.common.domain.req.LoginRequest;
import com.witdata.common.domain.req.RegisterRequest;
import com.witdata.common.domain.res.LoginResponse;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.RedisUtils;
import com.witdata.common.util.SnowflakeUtils;
import com.witdata.framework.mapper.UserMapper;
import com.witdata.security.domain.LoginUser;
import com.witdata.security.service.AuthService;
import com.witdata.security.utils.PasswordUtil;
import com.witdata.security.utils.TokenUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserBaseService userBaseService;
    private final SnowflakeUtils snowflakeUtils;
    private final TokenUtils tokenUtils;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        LoginResponse loginResponse = new LoginResponse();
        // 创建认证对象
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());
        // 利用认证信息，执行认证操作
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);
        Object principal = authentication.getPrincipal();
        if (principal instanceof LoginUser loginUser) {
            loginResponse.setToken(tokenUtils.createToken(loginUser));
        }
        return loginResponse;
    }

    @Override
    public void register(RegisterRequest registerRequest) {
        if (registerRequest.getUsername() == null || registerRequest.getPassword() == null) throw new GlobalException(Status.USERNAMEPASSWORDNOTFOUND);
        boolean exists = userBaseService.exists(new QueryWrapper().eq("username", registerRequest.getUsername()));
        if(exists) throw new GlobalException(Status.USERALREADYFOUND);
        String encodePassword = PasswordUtil.encode(registerRequest.getPassword());
        // 设置加密后的密码
        registerRequest.setPassword(encodePassword);
        // 转换为TUser
        TUser tUser = UserMapper.INSTANCE.toTUser(registerRequest);
        tUser.setId(snowflakeUtils.nextId());
        tUser.setCreateTime(LocalDateTime.now());
        boolean save = userBaseService.save(tUser);
        if (!save) throw new GlobalException(Status.USERREGISTERERROR);
    }

}
