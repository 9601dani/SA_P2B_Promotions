package com.eatsleep.promotion.promotion.application.ports.input;

import java.util.UUID;

public interface DeletePromotionByIdInputPort {
    void deletePromotionById(UUID promotionId);
}
