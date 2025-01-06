package com.witdata.common.util;

import com.witdata.common.domain.Status;
import com.witdata.common.exception.GlobalException;
import org.eclipse.paho.mqttv5.client.MqttClient;
import org.eclipse.paho.mqttv5.common.MqttException;

public class MqttUtils {
    private static MqttClient mqttClient = null;

    public static void setMqttClient(MqttClient mqttClient) {
        MqttUtils.mqttClient = mqttClient;
    }

    public static void sendMessage(String topic, String message) {
        if (mqttClient != null) {
            try {
                System.out.println("topic = " + topic);
                System.out.println("message = " + message);
                mqttClient.publish(topic, message.getBytes(), 1, false);
            } catch (MqttException e) {
                throw new GlobalException(Status.SENDMESSAGEERROR);
            }
        }
    }


}
