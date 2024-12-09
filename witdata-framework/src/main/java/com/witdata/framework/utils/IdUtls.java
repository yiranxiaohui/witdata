package com.witdata.framework.utils;

import com.witdata.common.util.SnowflakeUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class IdUtls {
    private final HttpServletRequest request;
    private final SnowflakeUtils snowflakeUtils;

    public Long getIdByRequest() {
        return (Long) request.getAttribute("userId");
    }

    public Long createId() {
        return snowflakeUtils.nextId();
    }
}
