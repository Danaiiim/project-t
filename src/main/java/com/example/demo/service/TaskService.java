package com.example.demo.service;

import com.example.demo.entity.Task;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.TaskRepository;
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
public class TaskService {

    TaskRepository activityRepository;

    public List<Task> findAll() {
        return activityRepository.findAll();
    }

    public Task findById(Long id) {
        return activityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        String.format("Task not found, task.id = [%s]", id)
                ));
    }

    public List<Task> findByDealId(Long dealId) {
        return activityRepository.findByDealId(dealId);
    }

    @Transactional
    public Task save(Task task) {
        return activityRepository.save(task);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!activityRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    String.format("Task not found, task.id = [%s]", id)
            );
        }
        activityRepository.deleteById(id);
    }
}