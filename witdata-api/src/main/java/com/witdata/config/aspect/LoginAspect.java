package com.witdata.config.aspect;

import com.witdata.config.log.AsyncLoginLog;
import com.witdata.common.domain.req.LoginRequest;
import com.witdata.mysql.base.service.UserLearningSessionService;
import com.witdata.mysql.domain.entity.TUser;
import com.witdata.mysql.domain.entity.UserLearningSession;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
    private static final Logger logger = LoggerFactory.getLogger(LoginAspect.class);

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
        try {
            // 1. 记录登录时间
            Date date = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String formattedDate = sdf.format(date);

            // 2. 更新Redis登录记录
            String dailyKey = loginRequest.getUsername() + date.getDay();
            redisTemplate.opsForValue().set(dailyKey, formattedDate, 1, TimeUnit.DAYS);
            redisTemplate.opsForValue().set(REDISKEYLOGIN + "userName", loginRequest.getUsername(), 1, TimeUnit.DAYS);

            // 3. 原子性递增登录次数
            String loginNumKey = LOGIN_NUM + loginRequest.getUsername();
//            redisTemplate.opsForValue().increment(loginNumKey, 1L);
//            redisTemplate.expire(loginNumKey, 86400, TimeUnit.SECONDS);

            TUser tuser = userLearningSessionService.selectByUserName(loginRequest.getUsername());
            if (tuser == null) {
                logger.error("用户不存在: {}", loginRequest.getUsername());
                return;
            }

            // 5. 更新学习时间
            long startTime = System.currentTimeMillis();
            long lastTime = System.currentTimeMillis();
            Long id = tuser.getId();

            if (Objects.isNull(userLearningSessionService.findByUsername(loginRequest.getUsername()))) {
                userLearningSessionService.saveUserName(id, loginRequest.getUsername(), startTime, lastTime);
            } else {
                userLearningSessionService.saveTimeByUserName(loginRequest.getUsername(), startTime, lastTime);
            }
        } catch (Exception e) {
            logger.error("登录记录失败: {}",  e.getMessage());
        }
    }
}