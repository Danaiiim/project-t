package com.example.demo.service;

import com.example.demo.entity.Analytics;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Transactional(readOnly = true)
public class AnalyticsService {

    AnalyticsCrudService analyticsCrudService;

    public List<Analytics> findAll() {
        return analyticsCrudService.findAll();
    }

    @Transactional
    public Analytics save(Analytics analytics) {
        return analyticsCrudService.save(analytics);
    }
}