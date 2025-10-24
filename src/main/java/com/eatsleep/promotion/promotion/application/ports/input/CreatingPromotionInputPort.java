package com.eatsleep.promotion.promotion.application.ports.input;

import com.eatsleep.promotion.promotion.application.usecase.create.CreatePromotionCase;

public interface CreatingPromotionInputPort {
    void createPromotion(CreatePromotionCase command);
}
