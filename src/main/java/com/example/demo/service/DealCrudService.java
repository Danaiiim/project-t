package com.example.demo.service;

import com.example.demo.entity.Deal;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.DealRepository;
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
public class DealCrudService {

    DealRepository dealRepository;

    @Transactional
    public Deal save(Deal deal) {
        return dealRepository.save(deal);
    }

    public Deal findById(Long id) {
        return dealRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("Deal not found, deal.id = [%s]", id)
                ));
    }

    public List<Deal> findAll() {
        return dealRepository.findAll();
    }

    public List<Deal> findByManagerId(Long managerId) {
        return dealRepository.findByManager_Id(managerId);
    }
}