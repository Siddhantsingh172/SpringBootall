package com.jobportal.applicationservice.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.*;

@Configuration
public class RabbitMQConfig {

    @Bean
    public Queue queue() {
        return new Queue("application.queue");
    }

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange("application.exchange");
    }

    @Bean
    public Binding binding(Queue queue, TopicExchange exchange) {
        return BindingBuilder
                .bind(queue)
                .to(exchange)
                .with("job.applied");
    }
}