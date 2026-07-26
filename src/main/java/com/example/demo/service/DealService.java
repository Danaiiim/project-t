package com.example.demo.service;

import com.example.demo.dto.UpdateStageRequest;
import com.example.demo.entity.Deal;
import com.example.demo.entity.DealStage;
import com.example.demo.entity.DealStageHistory;
import com.example.demo.entity.Task;
import com.example.demo.entity.TaskStatus;
import com.example.demo.entity.User;
import com.example.demo.repository.DealStageHistoryRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional(readOnly = true)
public class DealService {

    DealCrudService dealCrudService;
    TaskCrudService taskCrudService;
    UserCrudService userCrudService;
    DealStageHistoryRepository dealStageHistoryRepository;

    @Transactional
    public Deal createDeal(Deal deal) {
        Deal savedDeal = dealCrudService.save(deal);

        Task autoTask = Task.builder()
                .title("Связаться с клиентом")
                .description("Автоматическая задача при создании сделки")
                .deadline(OffsetDateTime.now().plusDays(1))
                .status(TaskStatus.NEW)
                .deal(savedDeal)
                .assignedTo(savedDeal.getManager())
                .build();

        taskCrudService.save(autoTask);

        return savedDeal;
    }

    public List<Deal> getAllDeals(Long managerId) {
        if (managerId != null) {
            return dealCrudService.findByManagerId(managerId);
        }
        return dealCrudService.findAll();
    }

    public Deal getDealById(Long id) {
        return dealCrudService.findById(id);
    }

    @Transactional
    public Deal updateStage(Long dealId, UpdateStageRequest request) {
        Deal deal = dealCrudService.findById(dealId);
        User user = userCrudService.findById(request.getChangedByUserId());

        if (DealStage.LOST.equals(request.getStage())) {
            if (request.getLossReason() == null || request.getLossReason().isBlank()) {
                throw new IllegalArgumentException("Причина поражения (lossReason) обязательна при переходе в этап 'LOST'");
            }
            deal.setLossReason(request.getLossReason());
        } else {
            deal.setLossReason(null);
        }

        DealStage oldStage = deal.getStage();
        deal.setStage(request.getStage());

        Deal updatedDeal = dealCrudService.save(deal);

        DealStageHistory history = DealStageHistory.builder()
                .deal(updatedDeal)
                .oldStage(oldStage != null ? oldStage.name() : null)
                .newStage(request.getStage() != null ? request.getStage().name() : null)
                .changedBy(user)
                .changedAt(OffsetDateTime.now())
                .build();

        dealStageHistoryRepository.save(history);

        return updatedDeal;
    }
}