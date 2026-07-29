package com.example.services;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import com.example.config.RabbitMqConfig;
import com.example.dto.OrderCreatedEvent;

@Service
public class OrderEventListener {

    @RabbitListener(
            queues = RabbitMqConfig.QUEUE,
            containerFactory = "rabbitListenerContainerFactory"
    )
    public void consumeOrder(OrderCreatedEvent event){

        System.out.println("Order Received : " + event.getOrderuserid());

        System.out.println("Processing order for user : " + event.getUsername());
    }
}