package com.eatsleep.promotion.promotion.application.usecase.delete;

import com.eatsleep.promotion.common.application.annotations.UseCase;
import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.promotion.application.ports.input.DeletePromotionByIdInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.DeletePromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindPromotionByIdOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class DeletePromotionByIdUseCase implements DeletePromotionByIdInputPort {

    private final DeletePromotionByIdOutputPort deletePromotionByIdOutputPort;
    private final FindPromotionByIdOutputPort findPromotionByIdOutputPort;

    @Override
    public void deletePromotionById(UUID promotionId) {
        if (findPromotionByIdOutputPort.findPromotionById(promotionId).isEmpty()){
            throw new EntityNotFount("Promocion no encontrada con el id : " + promotionId);
        }

        deletePromotionByIdOutputPort.deletePromotionById(promotionId);
    }
}
