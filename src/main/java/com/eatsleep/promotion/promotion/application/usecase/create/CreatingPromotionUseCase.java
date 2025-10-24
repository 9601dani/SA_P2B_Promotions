package com.eatsleep.promotion.promotion.application.usecase.create;

import com.eatsleep.promotion.common.application.annotations.UseCase;
import com.eatsleep.promotion.promotion.application.ports.input.CreatingPromotionInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.CreatingPromotionOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.NotificationNewPromotionEventPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreatingPromotionUseCase implements CreatingPromotionInputPort {

    private final CreatingPromotionOutputPort creatingPromotionOutputPort;
    private final NotificationNewPromotionEventPort notificationNewPromotionEventPort;

    @Override
    @Transactional
    public void createPromotion(CreatePromotionCase promotion) {
        PromotionDomainEntity domainEntity = promotion.toDomainEntity();
        creatingPromotionOutputPort.save(domainEntity);
        notificationNewPromotionEventPort.notifyNewPromotion(domainEntity);
    }
}
