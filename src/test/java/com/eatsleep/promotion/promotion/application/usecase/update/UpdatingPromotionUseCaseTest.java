package com.eatsleep.promotion.promotion.application.usecase.update;

import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.application.ports.output.FindPromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.UpdatingPromotionOutputPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdatingPromotionUseCaseTest {


    private static final UUID PROMOTION_ID = UUID.randomUUID();
    private static final String TITLE = "Nueva Promo 2025";
    private static final String DESCRIPTION = "Actualización de promo";
    private static final BigDecimal DISCOUNT = BigDecimal.valueOf(25);
    private static final boolean ACTIVE = true;
    private static final LocalDate START = LocalDate.now();
    private static final LocalDate END = LocalDate.now().plusDays(5);

    @Mock
    private UpdatingPromotionOutputPort updatingPromotionOutputPort;

    @Mock
    private FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @InjectMocks
    private UpdatingPromotionUseCase useCase;

    private UpdatePromotionCaseDto updateDto;

    @BeforeEach
    void setUp() {
        updateDto = new UpdatePromotionCaseDto(
                TITLE,
                DESCRIPTION,
                DISCOUNT,
                ACTIVE,
                START,
                END
        );
    }

    // ============================================================
    // ===================== CASO POSITIVO =========================
    // ============================================================

    @Test
    @DisplayName("updatePromotion() debe actualizar correctamente cuando la promoción existe")
    void shouldUpdatePromotionWhenExists() {
        // Arrange
        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.of(mock(PromotionDomainEntity.class)));

        // Act
        useCase.updatePromotion(PROMOTION_ID, updateDto);

        // Assert
        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verify(updatingPromotionOutputPort, times(1)).updatePromotion(eq(PROMOTION_ID), any());
        verifyNoMoreInteractions(findPromotionByIdOutputPort, updatingPromotionOutputPort);
    }

    // ============================================================
    // ===================== CASO NEGATIVO =========================
    // ============================================================

    @Test
    @DisplayName("updatePromotion() debe lanzar EntityNotFount cuando la promoción no existe")
    void shouldThrowExceptionWhenPromotionNotFound() {
        // Arrange
        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.empty());

        // Act + Assert
        EntityNotFount thrown = assertThrows(
                EntityNotFount.class,
                () -> useCase.updatePromotion(PROMOTION_ID, updateDto)
        );

        assertTrue(thrown.getMessage().contains(PROMOTION_ID.toString()));

        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verify(updatingPromotionOutputPort, never()).updatePromotion(any(), any());
    }
}
