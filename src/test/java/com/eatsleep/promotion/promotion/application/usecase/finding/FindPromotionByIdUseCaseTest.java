package com.eatsleep.promotion.promotion.application.usecase.finding;

import com.eatsleep.promotion.common.application.exception.EntityNotFount;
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
class FindPromotionByIdUseCaseTest {


    private static final UUID PROMOTION_ID = UUID.randomUUID();

    @Mock
    private FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @InjectMocks
    private FindPromotionByIdUseCase useCase;

    @BeforeEach
    void setUp() {}


    @Test
    @DisplayName("findPromotionById() debe retornar la promoción si existe")
    void shouldReturnPromotionWhenFound() {
        // Arrange
        PromotionDomainEntity entityMock = mock(PromotionDomainEntity.class);

        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.of(entityMock));

        // Act
        PromotionDomainEntity result = useCase.findPromotionById(PROMOTION_ID);

        // Assert
        assertNotNull(result);
        assertEquals(entityMock, result);

        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verifyNoMoreInteractions(findPromotionByIdOutputPort);
    }


    @Test
    @DisplayName("findPromotionById() debe lanzar EntityNotFount cuando no existe la promoción")
    void shouldThrowExceptionWhenNotFound() {
        // Arrange
        when(findPromotionByIdOutputPort.findPromotionById(PROMOTION_ID))
                .thenReturn(Optional.empty());

        // Act + Assert
        EntityNotFount thrown = assertThrows(
                EntityNotFount.class,
                () -> useCase.findPromotionById(PROMOTION_ID)
        );

        assertTrue(thrown.getMessage().contains("Promocion No encontrada"));

        verify(findPromotionByIdOutputPort, times(1)).findPromotionById(PROMOTION_ID);
        verifyNoMoreInteractions(findPromotionByIdOutputPort);
    }
}
