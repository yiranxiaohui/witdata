package com.witdata.grpc.service;

import com.alibaba.fastjson2.JSON;
import com.witdata.common.util.MqttUtils;
import com.witdata.common.domain.docker.Execute;
import org.springframework.util.ObjectUtils;

public class RecvService {

    public static void send(String data) {
        Execute execute = JSON.parseObject(data, Execute.class);
        if (!ObjectUtils.isEmpty(execute) && !ObjectUtils.isEmpty(execute.getId())) {
            String message = execute.getData();
            String cleanedMessage = message.replaceAll("\\u001b\\[[\\d;]*[mGKH]", "");
            MqttUtils.sendMessage("/execute/message/"+execute.getId(), cleanedMessage);
        }
    }
}
