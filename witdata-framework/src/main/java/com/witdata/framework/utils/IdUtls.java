package com.witdata.framework.utils;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdUtls {
    private final HttpServletRequest request;

    public Long getIdByRequest() {
        return (Long) request.getAttribute("userId");
    }
}
