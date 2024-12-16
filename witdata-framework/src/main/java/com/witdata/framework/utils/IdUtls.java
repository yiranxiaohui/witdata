package com.witdata.framework.utils;

import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.SnowflakeUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

@Component
@RequiredArgsConstructor
@Slf4j
public class IdUtls {
    private final HttpServletRequest request;
    private final SnowflakeUtils snowflakeUtils;

    public Long getUserIdByRequest() {
        Long userId = (Long) request.getAttribute("userId");
        if (ObjectUtils.isEmpty(userId)) {
            log.error("userId = {}", userId);
            throw new GlobalException(Status.TOKENFAILURE);
        }
        return userId;
    }

    public Long buildDockerPort() {

        return null;
    }

    public Long createId() {
        return snowflakeUtils.nextId();
    }
}
