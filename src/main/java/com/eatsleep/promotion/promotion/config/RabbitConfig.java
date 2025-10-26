package com.eatsleep.promotion.promotion.config;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {


    // === PROMOTION ===
    @Value("${rabbitmq.exchange.promotion:promotion.exchange}")
    private String promotionExchange;

    @Value("${rabbitmq.routing.promotion_created:promotion.created}")
    private String promotionCreatedRoutingKey;

    @Value("${rabbitmq.queues.promotion_created_notify:promotion.created.queue}")
    private String promotionCreatedQueue;



    // === PROMOTION CONFIGURATION ===
    @Bean
    public TopicExchange promotionExchange() {
        return new TopicExchange(promotionExchange, true, false);
    }

    @Bean
    public Queue promotionCreatedQueue() {
        return new Queue(promotionCreatedQueue, true);
    }

    @Bean
    public Binding promotionBinding(Queue promotionCreatedQueue, TopicExchange promotionExchange) {
        return BindingBuilder.bind(promotionCreatedQueue)
                .to(promotionExchange)
                .with(promotionCreatedRoutingKey);
    }

    // === COMMON ===
    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter converter) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(converter);
        return rabbitTemplate;
    }
}

