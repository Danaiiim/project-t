package com.example.demo.repository;

import com.example.demo.entity.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealRepository extends JpaRepository<Deal, Long> {


    List<Deal> findByManager_Id(Long managerId);


    List<Deal> findByContact_Id(Long contactId);
}