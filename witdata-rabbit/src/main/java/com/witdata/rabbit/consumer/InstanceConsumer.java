package com.witdata.rabbit.consumer;

import com.alibaba.fastjson2.JSON;
import com.witdata.rabbit.domain.HandleStatus;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageListener;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;

@Component
@Slf4j
@RequiredArgsConstructor
public class InstanceConsumer implements MessageListener {
    private final InstanceProducer instanceProducer;

    @Override
    public void onMessage(Message message) {
        new Thread(() -> {
            HandleStatus handleStatus = JSON.parseObject(message.getBody(), HandleStatus.class);
            HandleStatus lock = instanceProducer.getHandleStatusMap().get(handleStatus.getId());
            if (!ObjectUtils.isEmpty(lock)) {
                synchronized (lock) {
                    lock.setData(handleStatus.getData());
                    lock.notify();
                }
            }
        }).start();
    }
}
