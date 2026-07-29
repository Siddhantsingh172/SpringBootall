package com.cg.config;

import org.springframework.context.annotation.*;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE = "hospital.exchange";

    // Queues
    @Bean
    public Queue appointmentQueue() {
        return new Queue("appointment.queue");
    }

    @Bean
    public Queue billingQueue() {
        return new Queue("billing.queue");
    }

    @Bean
    public Queue prescriptionQueue() {
        return new Queue("prescription.queue");
    }

    // Exchange
    @Bean
    public DirectExchange exchange() {
        return new DirectExchange(EXCHANGE);
    }

    // Bindings
    @Bean
    public Binding appointmentBinding() {
        return BindingBuilder.bind(appointmentQueue())
                .to(exchange())
                .with("appointment.created");
    }

    @Bean
    public Binding billingBinding() {
        return BindingBuilder.bind(billingQueue())
                .to(exchange())
                .with("billing.generated");
    }

    @Bean
    public Binding prescriptionBinding() {
        return BindingBuilder.bind(prescriptionQueue())
                .to(exchange())
                .with("prescription.created");
    }
    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter converter) {

        SimpleRabbitListenerContainerFactory factory =
                new SimpleRabbitListenerContainerFactory();

        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(converter);

        return factory;
    }

    // JSON Converter
    @Bean
    public Jackson2JsonMessageConverter converter() {
        return new Jackson2JsonMessageConverter();
    }
}