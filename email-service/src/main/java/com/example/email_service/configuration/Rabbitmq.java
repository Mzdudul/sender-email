package com.example.email_service.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.amqp.core.Queue;
@Configuration
public class Rabbitmq {
   private static final String queueName = "email-queue";

    @Bean
    public Queue emailQueue() {
        return new Queue(queueName, true); 
    }

    
}
