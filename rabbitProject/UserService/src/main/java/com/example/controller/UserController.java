package com.example.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.dto.OrderCreatedEvent;
import com.example.services.OrderEventPublisher;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private OrderEventPublisher publisher;

    @PostMapping("/createorder")
    public String createOrder() {

        OrderCreatedEvent event =
                new OrderCreatedEvent(2L,102L,"Siddhant Singh");

        publisher.publishOrderCreatedEvent(event);

        return "Order Event Sent Successfully";
    }
}