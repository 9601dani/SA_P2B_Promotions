package com.eatsleep.promotion.promotion.infrastructure.inputadapter.mapper;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto.PromotionResponseDto;
import org.springframework.stereotype.Component;

@Component
public class PromotionResMapper {

    public PromotionResponseDto toResponseDto(PromotionDomainEntity domainEntity) {

        if (domainEntity == null) {
            return null;
        }

        return PromotionResponseDto.builder()
                .id(domainEntity.getId())
                .cinemaId(domainEntity.getCinemaId())
                .title(domainEntity.getTitle())
                .description(domainEntity.getDescription())
                .discountPercentage(domainEntity.getDiscountPercentage().doubleValue())
                .targetId(domainEntity.getTargetId())
                .targetType(domainEntity.getTargetType().name())
                .isActive(domainEntity.isActive())
                .startDate(domainEntity.getStartDate().toString())
                .endDate(domainEntity.getEndDate().toString())
                .build();
    }
}
