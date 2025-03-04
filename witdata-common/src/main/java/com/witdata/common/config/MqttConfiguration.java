//package com.witdata.common.config;
//
//import com.witdata.common.features.mqtt.MyMqttCallback;
//import com.witdata.common.util.IdUtils;
//import com.witdata.common.util.MqttUtils;
//import lombok.Data;
//import org.eclipse.paho.mqttv5.client.MqttClient;
//import org.eclipse.paho.mqttv5.client.MqttConnectionOptions;
//import org.eclipse.paho.mqttv5.common.MqttException;
//import org.springframework.boot.context.properties.ConfigurationProperties;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//
//@Data
//@Configuration
//@ConfigurationProperties(prefix = "mqtt")
//public class MqttConfiguration {
//
//    private String broker;
//
//    private String clientId;
//
//    private String username;
//
//    private String password;
//
//    @Bean
//    public MqttClient mqttClient() {
//        try {
//            MqttClient mqttClient = new MqttClient(broker, clientId + IdUtils.createId());
//            MqttConnectionOptions mqttConnectionOptions = new MqttConnectionOptions();
//            mqttConnectionOptions.setUserName(username);
//            mqttConnectionOptions.setPassword(password.getBytes());
//            mqttConnectionOptions.setCleanStart(true);
//            mqttClient.setManualAcks(false);
//            mqttClient.connect(mqttConnectionOptions);
//            mqttClient.setCallback(new MyMqttCallback());
//            MqttUtils.setMqttClient(mqttClient);
//            return mqttClient;
//        } catch (MqttException e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
