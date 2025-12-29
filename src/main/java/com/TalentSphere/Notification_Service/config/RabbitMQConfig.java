package com.TalentSphere.Notification_Service.config;

import org.springframework.amqp.core.Queue;


import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // 1. Ensure the Queue exists (Idempotent - won't duplicate if already exists)
    @Bean
    public Queue jobQueue() {
        return new Queue("jobQueue", false);
    }

    // 2. The JSON Converter (CRITICAL for reading the message)
    @Bean
    public MessageConverter jsonMessageConverter() {
        return new JacksonJsonMessageConverter();
    }

    // Note: We don't strictly need the 'RabbitTemplate' bean here
    // because we are only LISTENING, not sending.
    // But keeping the converter bean is essential.
}
