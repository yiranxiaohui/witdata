package com.witdata.rabbit.config;

import com.witdata.rabbit.consumer.InstanceConsumer;
import com.witdata.rabbit.service.InstanceMessageService;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InstanceConfiguration {

    @Bean
    public InstanceMessageService instanceMessageService(ConnectionFactory connectionFactory, InstanceConsumer instanceConsumer, RabbitAdmin rabbitAdmin) {
        InstanceMessageService instanceMessageService = new InstanceMessageService(connectionFactory, instanceConsumer, rabbitAdmin);
        instanceMessageService.addQueue("/server/recv");
        return instanceMessageService;
    }


}
