package com.eatsleep.promotion.promotion.application.ports.output;

import java.util.UUID;

public interface DeletePromotionByIdOutputPort {
    void deletePromotionById(UUID promotionId);
}
