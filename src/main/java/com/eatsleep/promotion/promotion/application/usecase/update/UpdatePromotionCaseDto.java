package com.eatsleep.promotion.promotion.application.usecase.update;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Value
@AllArgsConstructor
public class UpdatePromotionCaseDto {
    String title;
    String description;
    BigDecimal discountPercentage;
    boolean isActive;
    LocalDate startDate;
    LocalDate endDate;

    public PromotionDomainEntity toDomainEntity(){
        return new PromotionDomainEntity(
                this.title,
                this.description,
                this.discountPercentage,
                this.isActive,
                this.startDate,
                this.endDate
        );
    }
}


