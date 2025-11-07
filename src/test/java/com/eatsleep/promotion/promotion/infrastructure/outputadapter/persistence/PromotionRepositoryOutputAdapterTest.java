package com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence;

import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.domain.model.PromotionTargetType;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.entity.PromotionDBEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.mapper.PromotionRepositoryMapper;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.repository.PromotionDBRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PromotionRepositoryOutputAdapterTest {

    private static final UUID PROMOTION_ID = UUID.randomUUID();
    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final UUID TARGET_ID = UUID.randomUUID();

    @Mock
    private PromotionRepositoryMapper mapper;

    @Mock
    private PromotionDBRepository repository;

    @InjectMocks
    private PromotionRepositoryOutputAdapter adapter;

    private PromotionDomainEntity domain;
    private PromotionDBEntity dbEntity;

    @BeforeEach
    void setUp() {

        domain = new PromotionDomainEntity(
                CINEMA_ID,
                "Titulo valido para promocion",
                "Descripcion valida de promocion, mayor a 10 caracteres",
                BigDecimal.TEN,
                TARGET_ID,
                "MOVIE",
                LocalDate.now(),
                LocalDate.now().plusDays(5)
        );

        dbEntity = PromotionDBEntity.builder()
                .id(PROMOTION_ID)
                .cinemaId(CINEMA_ID)
                .title("Titulo valido para promocion")
                .description("Descripcion valida de promocion, mayor a 10 caracteres")
                .discountPercentage(BigDecimal.TEN)
                .targetId(TARGET_ID)
                .targetType(PromotionTargetType.MOVIE)
                .isActive(true)
                .startDate(LocalDate.now())
                .endDate(LocalDate.now().plusDays(5))
                .build();
    }



    @Test
    @DisplayName("save() debe mapear y guardar una promoción")
    void shouldSavePromotion() {
        when(mapper.toDBEntity(domain)).thenReturn(dbEntity);

        adapter.save(domain);

        verify(mapper, times(1)).toDBEntity(domain);
        verify(repository, times(1)).save(dbEntity);
        verifyNoMoreInteractions(mapper, repository);
    }


    @Test
    @DisplayName("listAllPromotionsByCinemaId() debe retornar lista mapeada")
    void shouldListPromotionsByCinemaId() {
        when(repository.findAllByCinemaId(CINEMA_ID)).thenReturn(List.of(dbEntity));
        when(mapper.toDomainEntity(dbEntity)).thenReturn(domain);

        List<PromotionDomainEntity> result = adapter.listAllPromotionsByCinemaId(CINEMA_ID);

        assertEquals(1, result.size());
        assertEquals(domain, result.get(0));

        verify(repository, times(1)).findAllByCinemaId(CINEMA_ID);
        verify(mapper, times(1)).toDomainEntity(dbEntity);
    }



    @Test
    @DisplayName("deletePromotionById() debe eliminar promoción por id")
    void shouldDeletePromotion() {
        adapter.deletePromotionById(PROMOTION_ID);

        verify(repository, times(1)).deleteById(PROMOTION_ID);
        verifyNoMoreInteractions(repository);
    }



    @Test
    @DisplayName("findPromotionById() debe retornar Optional con dominio mapeado")
    void shouldFindPromotionById() {
        when(repository.findById(PROMOTION_ID)).thenReturn(Optional.of(dbEntity));
        when(mapper.toDomainEntity(dbEntity)).thenReturn(domain);

        Optional<PromotionDomainEntity> result = adapter.findPromotionById(PROMOTION_ID);

        assertTrue(result.isPresent());
        assertEquals(domain, result.get());

        verify(repository, times(1)).findById(PROMOTION_ID);
        verify(mapper, times(1)).toDomainEntity(dbEntity);
    }


    @Test
    @DisplayName("updatePromotion() debe actualizar una promoción existente")
    void shouldUpdatePromotionWhenExists() {
        when(repository.findById(PROMOTION_ID)).thenReturn(Optional.of(dbEntity));

        adapter.updatePromotion(PROMOTION_ID, domain);

        verify(repository, times(1)).findById(PROMOTION_ID);
        verify(repository, times(1)).save(dbEntity);
    }


    @Test
    @DisplayName("updatePromotion() debe lanzar EntityNotFount cuando no existe la promoción")
    void shouldThrowExceptionWhenUpdatingNonExistingPromotion() {
        when(repository.findById(PROMOTION_ID)).thenReturn(Optional.empty());

        EntityNotFount thrown = assertThrows(
                EntityNotFount.class,
                () -> adapter.updatePromotion(PROMOTION_ID, domain)
        );

        assertTrue(thrown.getMessage().contains("Promotion not found"));

        verify(repository, times(1)).findById(PROMOTION_ID);
        verify(repository, never()).save(any());
    }


    @Test
    @DisplayName("findPromotionByTargetId() debe retornar lista mapeada")
    void shouldFindPromotionByTargetId() {
        when(repository.findAllByTargetId(TARGET_ID)).thenReturn(List.of(dbEntity));
        when(mapper.toDomainEntity(dbEntity)).thenReturn(domain);

        List<PromotionDomainEntity> result = adapter.findPromotionByTargetId(TARGET_ID);

        assertEquals(1, result.size());
        assertEquals(domain, result.get(0));

        verify(repository, times(1)).findAllByTargetId(TARGET_ID);
        verify(mapper, times(1)).toDomainEntity(dbEntity);
    }
}
