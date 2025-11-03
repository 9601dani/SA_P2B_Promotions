package com.eatsleep.promotion.promotion.application.usecase.finding;

import com.eatsleep.promotion.common.application.annotations.UseCase;
import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.application.ports.input.FindPromotionByIdInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindPromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindPromotionByIdUseCase implements FindPromotionByIdInputPort {

    private final FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @Override
    public PromotionDomainEntity findPromotionById(UUID promotionId) {
        return findPromotionByIdOutputPort.findPromotionById(promotionId)
                .orElseThrow(() -> new EntityNotFount("Promocion No encontrada"));
    }
}
