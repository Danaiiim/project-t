package com.example.demo.controller;

import com.example.demo.entity.Analytics;
import com.example.demo.service.AnalyticsService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AnalyticsController {

    AnalyticsService analyticsService;

    @GetMapping
    public ResponseEntity<List<Analytics>> getAnalytics() {
        return ResponseEntity.ok(analyticsService.findAll());
    }

    @PostMapping
    public ResponseEntity<Analytics> saveAnalytics(@RequestBody Analytics analytics) {
        return ResponseEntity.status(HttpStatus.CREATED).body(analyticsService.save(analytics));
    }
}