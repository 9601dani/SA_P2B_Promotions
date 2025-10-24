package com.eatsleep.promotion.promotion.infrastructure.outputadapter.event;

import com.eatsleep.promotion.common.infrastructure.exception.NotificationSendException;
import com.eatsleep.promotion.promotion.application.ports.output.NotificationNewPromotionEventPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.entity.PromotionDBEntity;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PromotionEventAdapter implements NotificationNewPromotionEventPort {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKey;

    public PromotionEventAdapter(AmqpTemplate amqpTemplate, Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "promotion.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.promotion_created", "promotion.created");
    }

    @Override
    public void notifyNewPromotion(PromotionDomainEntity domain) {
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("cinemaId", domain.getCinemaId());
            payload.put("targetId", domain.getTargetId());
            payload.put("targetType", domain.getTargetType().name());
            payload.put("title", domain.getTitle());
            payload.put("description", domain.getDescription());
            payload.put("discountPercentage", domain.getDiscountPercentage());
            payload.put("startDate", domain.getStartDate().toString());
            payload.put("endDate", domain.getEndDate().toString());

            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Se guardo la promocion, mas sin embargo no se notifico a los clientes");
        }
    }
}
