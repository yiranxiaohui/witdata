package com.witdata.config.aspect;

import com.witdata.config.log.AsyncLoginLog;
import com.witdata.common.domain.req.LoginRequest;
import com.witdata.mysql.base.service.UserLearningSessionService;
import com.witdata.mysql.domain.entity.TUser;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

import static com.witdata.common.constant.RedisConstant.REDISKEYLOGIN;
import static com.witdata.redisConstant.RedisConstants.LOGIN_NUM;

@Aspect
@Component
public class LoginAspect {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    @Autowired
    private UserLearningSessionService userLearningSessionService;

    @AfterReturning("@annotation(asyncLoginLog) && args(loginRequest,..)")
    public void afterLogin(AsyncLoginLog asyncLoginLog, LoginRequest loginRequest) {
        recordLoginInfoAsync(loginRequest);
    }

    @Async
    public void recordLoginInfoAsync(LoginRequest loginRequest) {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String formattedDate = sdf.format(date);
        redisTemplate.opsForValue().set(loginRequest.getUsername() + date.getDay(), formattedDate);
        redisTemplate.opsForValue().set(REDISKEYLOGIN + "userName", loginRequest.getUsername());

        String loginNumKey = LOGIN_NUM + loginRequest.getUsername();
        String loginCount = redisTemplate.opsForValue().get(loginNumKey);
        redisTemplate.opsForValue().set(loginNumKey, Objects.isNull(loginCount)
                ? "1" : String.valueOf(Integer.parseInt(loginCount) + 1));
        redisTemplate.expire(loginNumKey, 86400, TimeUnit.SECONDS);
        redisTemplate.expire(REDISKEYLOGIN + "userName", 86400, TimeUnit.SECONDS);

        long startTime = System.currentTimeMillis();
        long lastTime = System.currentTimeMillis();
        TUser tuser = userLearningSessionService.selectByUserName(loginRequest.getUsername());
        if(userLearningSessionService.findByUsername(loginRequest.getUsername()) == null) {
            userLearningSessionService.saveUserName(tuser.getId(),loginRequest.getUsername(), startTime, lastTime);
        } else {
            userLearningSessionService.saveTimeByUserName(loginRequest.getUsername(), startTime, lastTime);
        }
    }
}
