package com.example.email_service.configuration;

import org.springframework.context.annotation.Configuration;

import com.rabbitmq.client.AMQP.Queue;

@Configuration
public class Rabbitmq {
    private final String queueName = "email-queue";

    public Queue queue(){
    return new Queue();
    }

    
}
