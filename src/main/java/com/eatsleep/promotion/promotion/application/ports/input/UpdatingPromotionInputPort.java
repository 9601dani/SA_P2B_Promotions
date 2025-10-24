package com.eatsleep.promotion.promotion.application.ports.input;

import com.eatsleep.promotion.promotion.application.usecase.update.UpdatePromotionCaseDto;

import java.util.UUID;

public interface UpdatingPromotionInputPort {
    void updatePromotion(UUID promotionId, UpdatePromotionCaseDto updatePromotionCaseDto);
}
