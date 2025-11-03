package com.eatsleep.promotion.promotion.infrastructure.inputadapter.rest;

import com.eatsleep.promotion.common.infrastructure.annotation.WebAdapter;
import com.eatsleep.promotion.promotion.application.ports.input.CreatingPromotionInputPort;
import com.eatsleep.promotion.promotion.application.ports.input.FindPromotionByIdInputPort;
import com.eatsleep.promotion.promotion.application.ports.input.UpdatingPromotionInputPort;
import com.eatsleep.promotion.promotion.application.ports.output.DeletePromotionByIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindingAllPromotionsByCinemaIdOutputPort;
import com.eatsleep.promotion.promotion.application.ports.output.FindingPromotionByTargetIdOutputPort;
import com.eatsleep.promotion.promotion.application.usecase.create.CreatePromotionCase;
import com.eatsleep.promotion.promotion.application.usecase.update.UpdatePromotionCaseDto;
import com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto.CreatePromotionRequestDto;
import com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto.PromotionResponseDto;
import com.eatsleep.promotion.promotion.infrastructure.inputadapter.dto.UpdatePromotionRequestDto;
import com.eatsleep.promotion.promotion.infrastructure.inputadapter.mapper.PromotionResMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/promotions")
@WebAdapter
@RequiredArgsConstructor
public class PromotionControllerAdapter {

    private final CreatingPromotionInputPort creatingPromotionInputPort;
    private final FindingAllPromotionsByCinemaIdOutputPort findingAllPromotionsByCinemaIdOutputPort;
    private final FindingPromotionByTargetIdOutputPort findingPromotionByTargetIdOutputPort;
    private final UpdatingPromotionInputPort updatingPromotionInputPort;
    private final DeletePromotionByIdOutputPort deletePromotionByIdOutputPort;
    private final FindPromotionByIdInputPort findPromotionByIdInputPort;
    private final PromotionResMapper mapper;

    @PostMapping
    @Transactional
    public ResponseEntity<Void> createPromotion(@RequestBody @Valid CreatePromotionRequestDto requestDto) {
        CreatePromotionCase caseDto = requestDto.toCase();
        creatingPromotionInputPort.createPromotion(caseDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/cinema/{cinemaId}")
    public ResponseEntity<List<PromotionResponseDto>> getPromotionsByCinemaId(@PathVariable UUID cinemaId) {
        List<PromotionResponseDto> promotions = findingAllPromotionsByCinemaIdOutputPort.listAllPromotionsByCinemaId(cinemaId).
                stream()
                .map(mapper::toResponseDto)
                .toList();
        return ResponseEntity.ok(promotions);
    }

    @GetMapping("/target/{targetId}")
    public ResponseEntity<List<PromotionResponseDto>> getPromotionsByTargetId(@PathVariable UUID targetId) {
        List<PromotionResponseDto> promotions = findingPromotionByTargetIdOutputPort.findPromotionByTargetId(targetId).
                stream()
                .map(mapper::toResponseDto)
                .toList();
        return ResponseEntity.ok(promotions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PromotionResponseDto> getPromotionById(@PathVariable UUID id) {
        var promotion = findPromotionByIdInputPort.findPromotionById(id);
        return ResponseEntity.ok(mapper.toResponseDto(promotion));
    }

    @PutMapping("/{promotionId}")
    @Transactional
    public ResponseEntity<Void> updatePromotion(@PathVariable UUID promotionId,
                                                @RequestBody @Valid UpdatePromotionRequestDto requestDto) {
        UpdatePromotionCaseDto caseDto = requestDto.toCase();
        updatingPromotionInputPort.updatePromotion(promotionId, caseDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{promotionId}")
    @Transactional
    public ResponseEntity<Void> deletePromotion(@PathVariable UUID promotionId) {
        deletePromotionByIdOutputPort.deletePromotionById(promotionId);
        return ResponseEntity.noContent().build();
    }
}
