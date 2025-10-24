package com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.mapper;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.entity.PromotionDBEntity;
import org.springframework.stereotype.Component;

@Component
public class PromotionRepositoryMapper {

    public PromotionDBEntity toDBEntity(PromotionDomainEntity domainEntity) {
        if (domainEntity == null) {
            return null;
        }

        return PromotionDBEntity.builder()
                .cinemaId(domainEntity.getCinemaId())
                .title(domainEntity.getTitle())
                .description(domainEntity.getDescription())
                .discountPercentage(domainEntity.getDiscountPercentage())
                .targetId(domainEntity.getTargetId())
                .targetType(domainEntity.getTargetType())
                .startDate(domainEntity.getStartDate())
                .endDate(domainEntity.getEndDate())
                .isActive(domainEntity.isActive())
                .build();
    }

    public PromotionDomainEntity toDomainEntity(PromotionDBEntity dbEntity) {
        if (dbEntity == null) {
            return null;
        }
        return new PromotionDomainEntity(
                dbEntity.getId(),
                dbEntity.getCinemaId(),
                dbEntity.getTitle(),
                dbEntity.getDescription(),
                dbEntity.getDiscountPercentage(),
                dbEntity.getTargetId(),
                dbEntity.getTargetType(),
                dbEntity.isActive(),
                dbEntity.getStartDate(),
                dbEntity.getEndDate()
        );
    }

}
