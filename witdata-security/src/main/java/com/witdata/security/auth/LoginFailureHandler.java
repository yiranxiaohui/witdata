package com.witdata.security.auth;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.domain.Result;
import com.witdata.common.domain.Status;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.io.PrintWriter;

/**
 * DATETIME: 2024/2/2 22:04
 * USER: admin
 **/
@Component
public class LoginFailureHandler implements AuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception) throws IOException, ServletException {
        response.setContentType("application/json;charset=utf-8");
        PrintWriter out = response.getWriter();
        System.out.println("exception = " + exception);
        out.write(JSON.toJSONString(Result.ok(Status.LOGINERROR)));
        out.flush();
        out.close();
    }
}
