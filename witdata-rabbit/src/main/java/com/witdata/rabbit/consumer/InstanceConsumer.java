package com.witdata.rabbit.consumer;

import com.alibaba.fastjson2.JSON;
import com.rabbitmq.client.Channel;
import com.witdata.rabbit.display.ExecuteDisplay;
import com.witdata.rabbit.display.InstanceDisplay;
import com.witdata.rabbit.service.InstanceService;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.domain.HandleStatus;
import com.witdata.rabbit.producer.InstanceProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AcknowledgeMode;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageListener;
import org.springframework.amqp.rabbit.listener.api.ChannelAwareMessageListener;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;

@Component
@Slf4j
@RequiredArgsConstructor
public class InstanceConsumer implements ChannelAwareMessageListener {
    private final InstanceProducer instanceProducer;
    private final InstanceDisplay instanceDisplay;
    private final ExecuteDisplay executeDisplay;

    @Override
    public void onMessage(Message message, Channel channel) {
        new Thread(() -> {
            long deliveryTag = message.getMessageProperties().getDeliveryTag();
            HandleStatus handleStatus = JSON.parseObject(message.getBody(), HandleStatus.class);
            if (handleStatus.getHandle() == Handle.RegisterInstance) {
                instanceDisplay.registerInstance(handleStatus.getData());
            } else if (handleStatus.getHandle() == Handle.RunCommand) {
                executeDisplay.sendExecuteResponse(handleStatus.getData());
            }else {
                HandleStatus lock = instanceProducer.getHandleStatusMap().get(handleStatus.getId());
                if (!ObjectUtils.isEmpty(lock)) {
                    try {
                        channel.basicAck(deliveryTag, false);
                    } catch (IOException e) {
                        log.error("消息ACK处理失败！{}", e.getMessage());
                    }
                    synchronized (lock) {
                        lock.setStatus(handleStatus.getStatus());
                        lock.setData(handleStatus.getData());
                        lock.notify();
                    }
                } else {
                    try {
                        channel.basicNack(deliveryTag, false, true);
                    } catch (IOException e) {
                        log.error("消息重新入队失败！{}", e.getMessage());
                    }
                }
            }
        }).start();
    }

    @Override
    public void containerAckMode(AcknowledgeMode mode) {
        log.info("containerAckMode：{}", mode);
    }
}
