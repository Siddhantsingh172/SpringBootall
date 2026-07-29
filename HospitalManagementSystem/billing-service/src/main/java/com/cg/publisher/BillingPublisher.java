package com.cg.publisher;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;

import com.cg.entity.Billing;

@Service
public class BillingPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostConstruct
    public void init() {
        rabbitTemplate.setMessageConverter(new Jackson2JsonMessageConverter());
    }

    public void sendEvent(Billing bill) {
        rabbitTemplate.convertAndSend(
                "hospital.exchange",
                "billing.generated",
                bill
        );
    }
}