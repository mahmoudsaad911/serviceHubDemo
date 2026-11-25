package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.entity.Application;
import com.project.ServiceHub.demo.entity.Task;

import java.util.List;

public interface ApplicationService {
    Application findById(long id);

    List<Application> findByApplicantId(long applicantId);

    Application save(String message, Task task);

    void acceptApplication(long id);

    void rejectApplication(long id);

    void withdrawApplication(long id);
}
