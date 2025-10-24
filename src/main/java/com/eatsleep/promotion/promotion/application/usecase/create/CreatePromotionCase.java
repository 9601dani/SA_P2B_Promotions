package com.eatsleep.promotion.promotion.application.usecase.create;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Value
@AllArgsConstructor
public class CreatePromotionCase {
    UUID cinemaId;
    String title;
    String description;
    BigDecimal discountPercentage;
    UUID targetId;
    String targetType;
    LocalDate startDate;
    LocalDate endDate;

    public PromotionDomainEntity toDomainEntity() {
        return new PromotionDomainEntity(
                this.cinemaId,
                this.title,
                this.description,
                this.discountPercentage,
                this.targetId,
                this.targetType,
                this.startDate,
                this.endDate
        );
    }
}
