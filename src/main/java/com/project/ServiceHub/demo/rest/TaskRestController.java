package com.project.ServiceHub.demo.rest;

import com.project.ServiceHub.demo.entity.Task;
import com.project.ServiceHub.demo.enums.TaskStatus;
import com.project.ServiceHub.demo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
public class TaskRestController {

    private TaskService taskService;

    @Autowired
    public TaskRestController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping("/api/tasks")
    public List<Task> getAllTasks(){
        return taskService.findAll();
    }

    @GetMapping("/api/tasks/{id}")
    public Task getById(@PathVariable long id){
        return taskService.findById(id);
    }

    @PostMapping("/api/tasks")
    public Task createTask(@RequestBody Task task){
        return taskService.save(null, task.getTitle(),
                task.getDescription(),
                task.getCategory(),
                task.getBudget()
                );
    }

    @PutMapping("/api/tasks")
    public Task modifyTask(@RequestBody Task task){
        return taskService.save(
                task.getId(),
                  task.getTitle(),
                task.getDescription(),
                task.getCategory(),
                task.getBudget()
        );
    }

    @PatchMapping("/api/tasks/{id}/status")
    public Task changeStatus(
            @PathVariable long id,
            @RequestBody TaskStatus status
    ) {
        return taskService.changeStatus(id, status);
    }

}
