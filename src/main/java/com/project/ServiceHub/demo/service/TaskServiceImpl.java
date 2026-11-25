package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.dao.ApplicationRepository;
import com.project.ServiceHub.demo.dao.TaskRepository;
import com.project.ServiceHub.demo.entity.Application;
import com.project.ServiceHub.demo.entity.Task;
import com.project.ServiceHub.demo.entity.User;
import com.project.ServiceHub.demo.enums.TaskStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.access.AccessDeniedException;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;
    private final UserService userService;
    private final ApplicationRepository applicationRepository;
    public TaskServiceImpl(TaskRepository taskRepository, UserService userService, ApplicationRepository applicationRepository) {
        this.taskRepository = taskRepository;
        this.userService = userService;
        this.applicationRepository = applicationRepository;
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return userService.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Authenticated user not found"));
    }

    @Override
    public Task changeStatus(long id, TaskStatus newStatus) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        if (task.getOwner().getId() != getCurrentUser().getId()) {
            throw new AccessDeniedException("You cannot change this task's status");
        }

        boolean allowed =
                (task.getStatus() == TaskStatus.OPEN && newStatus == TaskStatus.CANCELLED)
                        || (task.getStatus() == TaskStatus.IN_PROGRESS
                        && (newStatus == TaskStatus.COMPLETED
                        || newStatus == TaskStatus.CANCELLED));

        if (!allowed) {
            throw new IllegalStateException("This status transition is not allowed");
        }

        task.setStatus(newStatus);
        task.setUpdatedAt(LocalDateTime.now());
        return taskRepository.save(task);
    }

    @Override
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task findById(long id) {
        Optional<Task> result = taskRepository.findById(id);

        Task task =null;
        if(result.isPresent()){
            task = result.get();
        }else{
            throw new RuntimeException("Can't find Task Id - " + id);
        }
        return task;
    }

    @Override
    public List<Task> findByOwner(long ownerId) {
        return taskRepository.findByOwner_Id(ownerId);
    }

    @Override
    public Task save(Long id, String title, String description, String category, BigDecimal budget) {
        Task task;
        if(id == null){
            task = new Task();
            task.setOwner(getCurrentUser()); // Resolve from SecurityContext
            task.setStatus(TaskStatus.OPEN);
            task.setCreatedAt(LocalDateTime.now());
        } else {
            task = taskRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Task not found"));

            if (task.getOwner().getId() != getCurrentUser().getId()) {
                throw new AccessDeniedException("You cannot modify this task");
            }
        }

        task.setTitle(title);
        task.setDescription(description);
        task.setCategory(category);
        task.setBudget(budget);
        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);

        }

    @Override
    public List<Application> findApplicationsByTaskId(long taskId) {
        return applicationRepository.findByTask_Id(taskId);
    }
}

