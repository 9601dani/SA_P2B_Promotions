package com.eatsleep.promotion.promotion.domain.model;

import com.eatsleep.promotion.common.application.exception.InvalidPropertyEntityDomain;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.UUID;

@Getter
public class PromotionDomainEntity {

    private UUID id;
    private UUID cinemaId;
    private String title;
    private String description;
    private BigDecimal discountPercentage;
    private UUID targetId;
    private PromotionTargetType targetType;
    private boolean isActive;
    private LocalDate startDate;
    private LocalDate endDate;


    // consturctor pensado para la creacion de promociones
    public PromotionDomainEntity(UUID cinemaId, String title, String description, BigDecimal discountPercentage, UUID targetId, String targetType, LocalDate startDate, LocalDate endDate) {
        this.cinemaId = cinemaId;
        this.title = title;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.targetId = targetId;
        this.isActive = true;
        this.startDate = startDate;
        this.endDate = endDate;
        this.convertTargetType(targetType);
        this.validate();
    }

    // para actulizacion de promociones
    public PromotionDomainEntity(String title, String description, BigDecimal discountPercentage, boolean isActive, LocalDate startDate, LocalDate endDate) {
        this.title = title;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.isActive = isActive;
        this.startDate = startDate;
        this.endDate = endDate;
        this.validate();
    }

    public PromotionDomainEntity(UUID id, UUID cinemaId, String title, String description, BigDecimal discountPercentage, UUID targetId, PromotionTargetType targetType, boolean isActive, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.title = title;
        this.description = description;
        this.discountPercentage = discountPercentage;
        this.targetId = targetId;
        this.targetType = targetType;
        this.isActive = isActive;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    private void convertTargetType(String targetType) {
        try {
            this.targetType = PromotionTargetType.valueOf(targetType.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPropertyEntityDomain(
                    "El tipo de promoción '" + targetType + "' no es válido. Valores permitidos: "
            );
        }
    }

    private void validate(){

        if (discountPercentage == null || discountPercentage.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPropertyEntityDomain("El descuento debe ser mayor a cero");
        }

        if (this.title == null || this.title.length() <= 3) {
            throw new InvalidPropertyEntityDomain("El nombre del snack debe tener mas de 3 caracteres");
        }

        if (this.description == null || this.description.length() <= 10) {
            throw new InvalidPropertyEntityDomain("La descripcion del snack debe tener mas de 10 caracteres");
        }

        if (startDate == null) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser nula");
        }

        if (endDate == null) {
            throw new InvalidPropertyEntityDomain("La fecha de fin no puede ser nula");
        }

        LocalDate today = LocalDate.now();
        if (startDate.isBefore(today)) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser menor a la fecha actual.");
        }

        if (startDate.isAfter(endDate)) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser mayor que la fecha de finalización.");
        }

    }
}
