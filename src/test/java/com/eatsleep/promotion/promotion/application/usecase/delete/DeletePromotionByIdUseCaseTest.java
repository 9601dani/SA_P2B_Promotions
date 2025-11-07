package com.eatsleep.promotion.promotion.application.usecase.delete;

import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.application.ports.output.DeletePromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindPromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class DeletePromotionByIdUseCaseTest {


    private static final UUID PROMOTION_ID = UUID.randomUUID();

    @Mock
    private DeletePromotionByIdOutputPort deletePromotionByIdOutputPort;

    @Mock
    private FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @InjectMocks
    private DeletePromotionByIdUseCase useCase;

    @BeforeEach
    void setUp() {}



    @Test
    @DisplayName("deletePromotionById() debe borrar la promoción cuando existe")
    void shouldDeletePromotionWhenExists() {
        // Arrange
        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.of(mock(PromotionDomainEntity.class)));

        // Act
        useCase.deletePromotionById(PROMOTION_ID);

        // Assert
        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verify(deletePromotionByIdOutputPort, times(1)).deletePromotionById(PROMOTION_ID);
        verifyNoMoreInteractions(findPromotionByIdOutputPort, deletePromotionByIdOutputPort);
    }

    // ============================================================
    // ===================== CASO NEGATIVO =========================
    // ============================================================

    @Test
    @DisplayName("deletePromotionById() debe lanzar EntityNotFount cuando la promoción no existe")
    void shouldThrowExceptionWhenPromotionDoesNotExist() {
        // Arrange
        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.empty());

        // Act + Assert
        EntityNotFount thrown = assertThrows(
                EntityNotFount.class,
                () -> useCase.deletePromotionById(PROMOTION_ID)
        );

        assertTrue(thrown.getMessage().contains(PROMOTION_ID.toString()));

        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verify(deletePromotionByIdOutputPort, never()).deletePromotionById(any());
    }
}
