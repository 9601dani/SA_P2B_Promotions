package com.eatsleep.promotion.promotion.application.usecase.update;

import com.eatsleep.promotion.common.application.annotations.UseCase;
import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.application.ports.input.UpdatingPromotionInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindPromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.UpdatingPromotionOutputPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@UseCase
@Validated
@RequiredArgsConstructor
public class UpdatingPromotionUseCase implements UpdatingPromotionInputPort {

    private final UpdatingPromotionOutputPort updatingPromotionOutputPort;
    private final FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @Override
    @Transactional
    public void updatePromotion(UUID promotionId, UpdatePromotionCaseDto updatePromotionCaseDto) {
        PromotionDomainEntity promotionDomain = updatePromotionCaseDto.toDomainEntity();

        if (findPromotionByIdOutputPort.findPromotionById(promotionId).isEmpty()){
            throw new EntityNotFount("Promocion no encontrada con el id : " + promotionId);
        }

        updatingPromotionOutputPort.updatePromotion(promotionId, promotionDomain);

    }
}
