package com.eatsleep.promotion.promotion.domain.model;

import com.eatsleep.promotion.common.application.exception.InvalidPropertyEntityDomain;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class PromotionDomainEntityTest {


    private static final UUID CINEMA_ID = UUID.randomUUID();
    private static final String TITLE = "Super Promo";
    private static final String BAD_TITLE = "Ab";

    private static final String DESCRIPTION = "Esta es una descripción válida.";
    private static final String BAD_DESCRIPTION = "Muy corta";

    private static final BigDecimal DISCOUNT = BigDecimal.valueOf(10);
    private static final BigDecimal BAD_DISCOUNT = BigDecimal.ZERO;

    private static final UUID TARGET_ID = UUID.randomUUID();

    private static final String TARGET_TYPE = "MOVIE";
    private static final String INVALID_TARGET_TYPE = "INVALID_TYPE";

    private static final LocalDate TODAY = LocalDate.now();
    private static final LocalDate START_DATE = TODAY.plusDays(1);
    private static final LocalDate END_DATE = TODAY.plusDays(2);
    private static final LocalDate BAD_START_DATE = TODAY.minusDays(1);



    @Test
    @DisplayName("Debe crear la promoción correctamente cuando todos los datos son válidos")
    void shouldCreatePromotionWhenDataIsValid() {
        PromotionDomainEntity entity = new PromotionDomainEntity(
                CINEMA_ID,
                TITLE,
                DESCRIPTION,
                DISCOUNT,
                TARGET_ID,
                TARGET_TYPE,
                START_DATE,
                END_DATE
        );

        assertNotNull(entity);
        assertTrue(entity.isActive());
        assertEquals(TARGET_ID, entity.getTargetId());
        assertEquals(PromotionTargetType.MOVIE, entity.getTargetType());
    }


    @Test
    @DisplayName("Debe convertir correctamente el targetType")
    void shouldConvertTargetTypeCorrectly() {
        PromotionDomainEntity entity = new PromotionDomainEntity(
                CINEMA_ID,
                TITLE,
                DESCRIPTION,
                DISCOUNT,
                TARGET_ID,
                TARGET_TYPE,
                START_DATE,
                END_DATE
        );

        assertEquals(PromotionTargetType.MOVIE, entity.getTargetType());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el targetType es inválido")
    void shouldThrowWhenTargetTypeIsInvalid() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        TITLE,
                        DESCRIPTION,
                        DISCOUNT,
                        TARGET_ID,
                        INVALID_TARGET_TYPE,
                        START_DATE,
                        END_DATE
                )
        );
    }


    @Test
    @DisplayName("Debe fallar cuando el descuento es menor o igual a cero")
    void shouldThrowWhenDiscountInvalid() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        TITLE,
                        DESCRIPTION,
                        BAD_DISCOUNT,
                        TARGET_ID,
                        TARGET_TYPE,
                        START_DATE,
                        END_DATE
                )
        );
    }

    @Test
    @DisplayName("Debe fallar cuando el título es muy corto")
    void shouldThrowWhenTitleTooShort() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        BAD_TITLE,
                        DESCRIPTION,
                        DISCOUNT,
                        TARGET_ID,
                        TARGET_TYPE,
                        START_DATE,
                        END_DATE
                )
        );
    }

    @Test
    @DisplayName("Debe fallar cuando la descripción es muy corta")
    void shouldThrowWhenDescriptionTooShort() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        TITLE,
                        BAD_DESCRIPTION,
                        DISCOUNT,
                        TARGET_ID,
                        TARGET_TYPE,
                        START_DATE,
                        END_DATE
                )
        );
    }

    @Test
    @DisplayName("Debe fallar cuando startDate es menor a la fecha actual")
    void shouldThrowWhenStartDateIsPast() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        TITLE,
                        DESCRIPTION,
                        DISCOUNT,
                        TARGET_ID,
                        TARGET_TYPE,
                        BAD_START_DATE,
                        END_DATE
                )
        );
    }

    @Test
    @DisplayName("Debe fallar cuando startDate es mayor que endDate")
    void shouldThrowWhenStartDateAfterEndDate() {
        assertThrows(InvalidPropertyEntityDomain.class, () ->
                new PromotionDomainEntity(
                        CINEMA_ID,
                        TITLE,
                        DESCRIPTION,
                        DISCOUNT,
                        TARGET_ID,
                        TARGET_TYPE,
                        END_DATE,
                        START_DATE
                )
        );
    }
}
