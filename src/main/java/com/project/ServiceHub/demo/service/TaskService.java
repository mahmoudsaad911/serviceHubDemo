package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.entity.Application;
import com.project.ServiceHub.demo.entity.Task;
import com.project.ServiceHub.demo.enums.TaskStatus;

import java.math.BigDecimal;
import java.util.List;

public interface TaskService {

    Task changeStatus(long id, TaskStatus newStatus);
    List<Task> findAll();
    Task findById(long id);
    List<Task> findByOwner(long ownerId);
    Task save(Long id, String title, String description, String category, BigDecimal budget);
    List<Application> findApplicationsByTaskId(long taskId);
}
