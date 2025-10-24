package com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto;

import com.eatsleep.promotion.promotion.application.usecase.create.CreatePromotionCase;
import com.eatsleep.promotion.promotion.application.usecase.update.UpdatePromotionCaseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record UpdatePromotionRequestDto(

        @NotBlank
        String title,
        @NotBlank
        String description,
        @PositiveOrZero
        BigDecimal discountPercentage,
        boolean isActive,
        @NotBlank
        String startDate,
        @NotBlank
        String endDate
) {

    public UpdatePromotionCaseDto toCase(){
        return new UpdatePromotionCaseDto(
                this.title,
                this.description,
                this.discountPercentage,
                this.isActive,
                LocalDate.parse(this.startDate),
                LocalDate.parse(this.endDate)
        );
    }
}
