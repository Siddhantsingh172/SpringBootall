package com.jobportal.userservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserEventPublisher {

    private static final Logger logger = LoggerFactory.getLogger(UserEventPublisher.class);

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendUserCreatedEvent(String message) {

        rabbitTemplate.convertAndSend("user.exchange", "user.created", message);

        logger.info("📤 Event Sent: {}", message);
    }
}