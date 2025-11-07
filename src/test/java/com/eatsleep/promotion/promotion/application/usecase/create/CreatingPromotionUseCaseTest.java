package com.eatsleep.promotion.promotion.application.usecase.create;

import com.eatsleep.promotion.promotion.application.ports.input.CreatingPromotionInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.CreatingPromotionOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.NotificationNewPromotionEventPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class CreatingPromotionUseCaseTest {


    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final String TITLE = "Promo Octubre";
    private static final String DESCRIPTION = "50% de descuento";
    private static final BigDecimal DISCOUNT = BigDecimal.valueOf(50);
    private static final UUID TARGET_ID = UUID.randomUUID();
    private static final String TARGET_TYPE = "MOVIE";
    private static final LocalDate START_DATE = LocalDate.now();
    private static final LocalDate END_DATE = LocalDate.now().plusDays(10);

    @Mock
    private CreatingPromotionOutputPort creatingPromotionOutputPort;

    @Mock
    private NotificationNewPromotionEventPort notificationNewPromotionEventPort;

    @InjectMocks
    private CreatingPromotionUseCase useCase;

    private CreatePromotionCase promotionCase;

    @BeforeEach
    void setUp() {
        promotionCase = new CreatePromotionCase(
                CINEMA_ID,
                TITLE,
                DESCRIPTION,
                DISCOUNT,
                TARGET_ID,
                TARGET_TYPE,
                START_DATE,
                END_DATE
        );
    }



    @Test
    @DisplayName("createPromotion() debe guardar la promoción y notificar el evento correctamente")
    void shouldSavePromotionAndNotifyEvent() {
        // Act
        useCase.createPromotion(promotionCase);

        // Assert
        // Verificar que toDomainEntity produjo algo que se envió a save()
        verify(creatingPromotionOutputPort, times(1)).save(any());
        verify(notificationNewPromotionEventPort, times(1)).notifyNewPromotion(any());

        verifyNoMoreInteractions(creatingPromotionOutputPort, notificationNewPromotionEventPort);
    }


    @Test
    @DisplayName("createPromotion() debe propagar excepciones del OutputPort")
    void shouldPropagateExceptionWhenSavingFails() {
        // Arrange
        doThrow(new RuntimeException("Error al guardar"))
                .when(creatingPromotionOutputPort)
                .save(any());

        // Act + Assert
        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> useCase.createPromotion(promotionCase)
        );

        assertEquals("Error al guardar", thrown.getMessage());

        // verify only save() se llamó, notify() nunca debería ejecutarse
        verify(creatingPromotionOutputPort, times(1)).save(any());
        verify(notificationNewPromotionEventPort, never()).notifyNewPromotion(any());
    }
}