package com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto;

import com.eatsleep.promotion.promotion.application.usecase.create.CreatePromotionCase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record CreatePromotionRequestDto(
        @NotNull
        UUID cinemaId,
        @NotBlank
        String title,
        @NotBlank
        String description,
        @PositiveOrZero
        BigDecimal discountPercentage,
        @NotNull
        UUID targetId,
        @NotBlank
        String targetType,
        @NotBlank
        String startDate,
        @NotBlank
        String endDate
) {

    public CreatePromotionCase toCase(){
        return new CreatePromotionCase(
                this.cinemaId,
                this.title,
                this.description,
                this.discountPercentage,
                this.targetId,
                this.targetType,
                LocalDate.parse(this.startDate),
                LocalDate.parse(this.endDate)
        );
    }
}
