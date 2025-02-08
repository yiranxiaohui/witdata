package com.witdata.rabbit.consumer;

import com.alibaba.fastjson2.JSON;
import com.witdata.rabbit.display.ExecuteDisplay;
import com.witdata.rabbit.display.InstanceDisplay;
import com.witdata.rabbit.service.InstanceService;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.domain.HandleStatus;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageListener;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
@RequiredArgsConstructor
public class InstanceConsumer implements MessageListener {
    private final InstanceProducer instanceProducer;
    private final InstanceDisplay instanceDisplay;
    private final ExecuteDisplay executeDisplay;


    @Override
    public void onMessage(Message message) {
        new Thread(() -> {
            HandleStatus handleStatus = JSON.parseObject(message.getBody(), HandleStatus.class);
            if (handleStatus.getHandle() == Handle.RegisterInstance) {
                instanceDisplay.registerInstance(handleStatus.getData());
            } else if (handleStatus.getHandle() == Handle.RunCommand) {
                executeDisplay.sendExecuteResponse(handleStatus.getData());
            }else {
                HandleStatus lock = instanceProducer.getHandleStatusMap().get(handleStatus.getId());
                if (!ObjectUtils.isEmpty(lock)) {
                    synchronized (lock) {
                        lock.setStatus(handleStatus.getStatus());
                        lock.setData(handleStatus.getData());
                        lock.notify();
                    }
                }
            }
        }).start();
    }
}
