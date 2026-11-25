package com.project.ServiceHub.demo.dao;

import com.project.ServiceHub.demo.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner_Id(long ownerId);
}
