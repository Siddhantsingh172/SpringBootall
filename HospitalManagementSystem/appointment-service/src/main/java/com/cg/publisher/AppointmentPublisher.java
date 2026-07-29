package com.cg.publisher;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.stereotype.Service;

import com.cg.dto.AppointmentEvent;

import jakarta.annotation.PostConstruct;

@Service
public class AppointmentPublisher {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostConstruct
    public void init() {
        rabbitTemplate.setMessageConverter(new Jackson2JsonMessageConverter());
    }

    public void sendEvent(AppointmentEvent event) {
        rabbitTemplate.convertAndSend(
                "hospital.exchange",
                "appointment.created",
                event
        );
    }
}