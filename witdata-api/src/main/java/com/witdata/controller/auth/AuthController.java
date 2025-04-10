package com.witdata.controller.auth;

import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import com.witdata.common.domain.dto.CaptchaDto;
import com.witdata.common.domain.dto.UserRoleDto;
import com.witdata.common.domain.req.LoginRequest;
import com.witdata.common.domain.req.RegisterRequest;
import com.witdata.common.domain.res.LoginResponse;
import com.witdata.config.log.AsyncLoginLog;
import com.witdata.mysql.base.service.UserLearningSessionService;
import com.witdata.redisConstant.RedisConstants;
import com.witdata.security.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Objects;
import static com.witdata.common.constant.RedisConstant.REDISKEYLOGIN;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    @AsyncLoginLog
    public Result<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = authService.login(loginRequest);
        return Result.ok(Status.LOGINSUCCESS, loginResponse);
    }

    @PostMapping("/register")
    public Result<String> register(@RequestBody RegisterRequest registerRequest) {
        authService.register(registerRequest);
        return Result.ok(Status.REGISTERSUCCESS);
    }

    @PostMapping("/logout")
    public Result<String> logout() {
        authService.logout();
        return Result.ok(Status.LOGOUTSUCCESS);
    }

    @GetMapping("/captcha")
    public Result<CaptchaDto> getCaptcha() {
        CaptchaDto captcha = authService.getCaptcha();
        return Result.ok(Status.SUCCESS.getMsg(), captcha);
    }

    @PostMapping("/user/role/add")
    public Result<String> addUserRole(@RequestBody UserRoleDto userRole) {
        authService.saveUserRole(userRole);
        return Result.ok(Status.ROLESAVESUCCESS);
    }

}
