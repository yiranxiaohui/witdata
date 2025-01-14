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
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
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

    public <T> String send(Long instanceId, Handle handle, T data) throws GlobalException {
        String queue = "/instance/" + instanceId;
        Long id = IdUtils.createId();
        HandleStatus handleStatus = HandleStatus.builder()
                .id(id)
                .status(HandleStatus.Status.Waiting)
                .handle(handle)
                .data(JSON.toJSONString(data))
                .build();
        handleStatusMap.put(id, handleStatus);
        MessageProperties properties = new MessageProperties();
        properties.setExpiration("300000");
        Message message = new Message(JSON.toJSONString(handleStatus).getBytes(), properties);
        rabbitTemplate.send(queue, message);
        log.trace("发送到队列{}成功！", queue);
        handleStatus.setData(null);
        synchronized (handleStatus) {
            try {
                handleStatus.wait(30000);
                if (handleStatus.getStatus() == HandleStatus.Status.Waiting) {
                    throw new GlobalException(Status.SERVERERROR);
                }
                handleStatusMap.remove(id);
                return handleStatus.getData();
            } catch (Exception e) {
                throw new GlobalException(Status.SERVERERROR);
            }
        }
    }

    public <T> void syncSend(Long instanceId, Handle handle,T data) {
        String jsonString = JSON.toJSONString(data);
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
