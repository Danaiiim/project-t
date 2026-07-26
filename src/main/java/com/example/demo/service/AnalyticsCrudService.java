package com.example.demo.service;

import com.example.demo.entity.Analytics;
import com.example.demo.repository.AnalyticsRepository;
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
public class AnalyticsCrudService {

    AnalyticsRepository analyticsRepository;

    @Transactional
    public Analytics save(Analytics analytics) {
        return analyticsRepository.save(analytics);
    }

    public List<Analytics> findAll() {
        return analyticsRepository.findAll();
    }
}