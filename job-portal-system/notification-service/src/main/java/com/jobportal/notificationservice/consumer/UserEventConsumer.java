package com.jobportal.notificationservice.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class UserEventConsumer {

    private static final Logger logger =
            LoggerFactory.getLogger(UserEventConsumer.class);

    @RabbitListener(queues = "user.queue")
    public void receiveMessage(String message) {

        logger.info("📩 Notification Received: {}", message);
    }
}