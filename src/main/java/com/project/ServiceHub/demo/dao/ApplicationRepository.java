package com.project.ServiceHub.demo.dao;

import com.project.ServiceHub.demo.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByTask_Id(long taskId);
    List<Application> findByApplicant_Id(long applicantId);
}
