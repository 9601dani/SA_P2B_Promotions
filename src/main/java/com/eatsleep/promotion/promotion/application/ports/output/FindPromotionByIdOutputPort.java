package com.eatsleep.promotion.promotion.application.ports.output;

import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindPromotionByIdOutputPort {
    Optional<PromotionDomainEntity> findPromotionById(UUID promotionId);
}
