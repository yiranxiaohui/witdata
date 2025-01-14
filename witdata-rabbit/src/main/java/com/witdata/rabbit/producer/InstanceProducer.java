package com.witdata.rabbit.producer;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import com.witdata.common.util.IdUtils;
import com.witdata.rabbit.domain.Handle;
import com.witdata.rabbit.domain.HandleStatus;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
@Data
@Slf4j
public class InstanceProducer {
    private final RabbitTemplate rabbitTemplate;
    private final Map<Long, HandleStatus> handleStatusMap;

    public <T> String send(Long instanceId, Handle handle,T data) {
        String queue = "/instance/" + instanceId;
        Long id = IdUtils.createId();
        HandleStatus handleStatus = HandleStatus.builder()
                .id(id)
                .handle(handle)
                .data(JSON.toJSONString(data))
                .build();
        handleStatusMap.put(id, handleStatus);
        rabbitTemplate.convertAndSend(queue, JSON.toJSONString(handleStatus));
        synchronized (handleStatus) {
            try {
                handleStatus.wait();
                return handleStatus.getData();
            } catch (InterruptedException e) {
                throw new GlobalException(Status.SERVERERROR);
            }
        }
    }

    public <T> void syncSend(Long instanceId, Handle handle,T data) {
        String jsonString = JSON.toJSONString(data);
        System.out.println("jsonString = " + jsonString);
        HandleStatus handleStatus = HandleStatus.builder()
                .id(IdUtils.createId())
                .handle(handle)
                .data(jsonString)
                .build();
        String queue = "/instance/" + instanceId;
        log.info("发送消息到队列{}成功！",queue);
        rabbitTemplate.convertAndSend(queue, JSON.toJSONString(handleStatus));
    }
}
