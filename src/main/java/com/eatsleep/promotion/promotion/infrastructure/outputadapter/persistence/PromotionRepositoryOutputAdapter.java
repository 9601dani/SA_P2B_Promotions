package com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence;

import com.eatsleep.promotion.common.application.exception.EntityNotFount;
import com.eatsleep.promotion.common.infrastructure.annotation.PersistenceAdapter;
import com.eatsleep.promotion.promotion.application.ports.output.*;
import com.eatsleep.promotion.promotion.domain.model.PromotionDomainEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.entity.PromotionDBEntity;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.mapper.PromotionRepositoryMapper;
import com.eatsleep.promotion.promotion.infrastructure.outputadapter.persistence.repository.PromotionDBRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class PromotionRepositoryOutputAdapter implements CreatingPromotionOutputPort, FindingAllPromotionsByCinemaIdOutputPort,
        DeletePromotionByIdOutputPort, FindPromotionByIdOutputPort, UpdatingPromotionOutputPort,
        FindingPromotionByTargetIdOutputPort{

    private final PromotionRepositoryMapper mapper;
    private final PromotionDBRepository repository;

    @Override
    @Transactional
    public void save(PromotionDomainEntity promotionDomain) {
        PromotionDBEntity dbEntity = mapper.toDBEntity(promotionDomain);
        repository.save(dbEntity);
    }

    @Override
    public List<PromotionDomainEntity> listAllPromotionsByCinemaId(UUID cinemaId) {
        return repository.findAllByCinemaId(cinemaId).stream()
                .map(mapper::toDomainEntity)
                .toList();
    }

    @Override
    public void deletePromotionById(UUID promotionId) {
        repository.deleteById(promotionId);
    }

    @Override
    public Optional<PromotionDomainEntity> findPromotionById(UUID promotionId) {
        return repository.findById(promotionId)
                .map(mapper::toDomainEntity);
    }

    @Override
    @Transactional
    public void updatePromotion(UUID promotionId, PromotionDomainEntity domainEntity) {
        PromotionDBEntity findPromotion = repository.findById(promotionId)
                .orElseThrow(() -> new EntityNotFount("Promotion not found with id: " + promotionId));

        findPromotion.setActive(domainEntity.isActive());
        findPromotion.setDescription(domainEntity.getDescription());
        findPromotion.setTitle(domainEntity.getTitle());
        findPromotion.setStartDate(domainEntity.getStartDate());
        findPromotion.setEndDate(domainEntity.getEndDate());
        findPromotion.setDiscountPercentage(domainEntity.getDiscountPercentage());

        repository.save(findPromotion);
    }

    @Override
    public List<PromotionDomainEntity> findPromotionByTargetId(UUID targetId) {
        return repository.findAllByTargetId(targetId).stream()
                .map(mapper::toDomainEntity)
                .toList();
    }
}
