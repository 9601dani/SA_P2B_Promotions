package com.eatsleep.promotion.promotion.application.usecase.list;

import com.eatsleep.promotion.common.application.annotations.UseCase;
import com.eatsleep.promotion.promotion.application.ports.input.ListAllPromotionsByCinemaIdInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindingAllPromotionsByCinemaIdOutputPort;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllPromotionsByCinemaIdUseCase implements ListAllPromotionsByCinemaIdInputPort {

    private final FindingAllPromotionsByCinemaIdOutputPort findingAllPromotionsByCinemaIdOutputPort;

    @Override
    public List<PromotionDomainEntity> listAllPromotionsByCinemaId(UUID cinemaId) {
        return findingAllPromotionsByCinemaIdOutputPort.listAllPromotionsByCinemaId(cinemaId);
    }
}
