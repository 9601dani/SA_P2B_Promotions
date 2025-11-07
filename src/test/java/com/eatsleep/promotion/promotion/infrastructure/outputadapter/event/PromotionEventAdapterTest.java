package com.eatsleep.promotion.promotion.infrastructure.outputadapter.event;

import com.eatsleep.promotion.common.infrastructure.exception.NotificationSendException;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.domain.model.PromotionTargetType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.amqp.core.AmqpTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PromotionEventAdapterTest {


    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final String TITLE = "Titulo valido para promocion";
    private static final String DESCRIPTION = "Descripcion valida, mayor a 10 caracteres";
    private static final BigDecimal DISCOUNT = BigDecimal.valueOf(50);
    private static final LocalDate START = LocalDate.now();
    private static final LocalDate END = LocalDate.now().plusDays(5);
    private static final PromotionTargetType TARGET_TYPE = PromotionTargetType.MOVIE;

    private static final String EXCHANGE = "promotion.exchange";
    private static final String ROUTING_KEY = "promotion.created";

    @Mock
    private AmqpTemplate amqpTemplate;

    @Mock
    private Environment env;

    private PromotionEventAdapter adapter;
    private PromotionDomainEntity domain;

    @BeforeEach
    void setUp() {
        // given (AAA → Arrange)
        when(env.getProperty("rabbitmq.exchange", EXCHANGE)).thenReturn(EXCHANGE);
        when(env.getProperty("rabbitmq.routing.promotion_created", ROUTING_KEY)).thenReturn(ROUTING_KEY);

        adapter = new PromotionEventAdapter(amqpTemplate, env);

        domain = new PromotionDomainEntity(
                CINEMA_ID,
                TITLE,
                DESCRIPTION,
                DISCOUNT,
                TARGET_ID,
                TARGET_TYPE.name(),
                START,
                END
        );
    }



    @Test
    @DisplayName("notifyNewPromotion() debe enviar evento correctamente")
    void shouldSendEventSuccessfully() {
        // given (AAA → Arrange)
        // domain ya preparado en setUp()

        // when (AAA → Act)
        adapter.notifyNewPromotion(domain);

        // then (AAA → Assert)
        verify(amqpTemplate, times(1))
                .convertAndSend(eq(EXCHANGE), eq(ROUTING_KEY), anyMap());

        verifyNoMoreInteractions(amqpTemplate);
    }


    @Test
    @DisplayName("notifyNewPromotion() debe lanzar NotificationSendException si ocurre un error")
    void shouldThrowNotificationSendExceptionWhenSendingFails() {
        // given
        doThrow(new RuntimeException("AMQP ERROR"))
                .when(amqpTemplate)
                .convertAndSend(eq(EXCHANGE), eq(ROUTING_KEY), anyMap());

        // when + then
        NotificationSendException thrown = assertThrows(
                NotificationSendException.class,
                () -> adapter.notifyNewPromotion(domain)
        );

        assertEquals(
                "Se guardo la promocion, mas sin embargo no se notifico a los clientes",
                thrown.getMessage()
        );

        verify(amqpTemplate, times(1))
                .convertAndSend(eq(EXCHANGE), eq(ROUTING_KEY), anyMap());
    }
}
