package com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.mapper;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.entity.PromotionDBEntity;
import org.springframework.stereotype.Component;

@Component
public class PromotionRepositoryMapper {

    public PromotionDBEntity toDBEntity(PromotionDomainEntity domainEntity) {
        return null;

    }

    public PromotionDomainEntity toDomainEntity(PromotionDBEntity dbEntity) {
        return null;
    }

}
