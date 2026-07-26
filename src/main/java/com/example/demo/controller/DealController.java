package com.example.demo.controller;

import com.example.demo.dto.UpdateStageRequest;
import com.example.demo.entity.Deal;
import com.example.demo.service.DealService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/deals")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class DealController {

    DealService dealService;

    @PostMapping
    public ResponseEntity<Deal> createDeal(@RequestBody Deal deal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(dealService.createDeal(deal));
    }

    @GetMapping
    public ResponseEntity<List<Deal>> getAllDeals(@RequestParam(required = false) Long managerId) {
        return ResponseEntity.ok(dealService.getAllDeals(managerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Deal> getDealById(@PathVariable Long id) {
        return ResponseEntity.ok(dealService.getDealById(id));
    }

    @PatchMapping("/{id}/stage")
    public ResponseEntity<Deal> updateStage(@PathVariable Long id, @RequestBody UpdateStageRequest request) {
        return ResponseEntity.ok(dealService.updateStage(id, request));
    }
}