package com.project.ServiceHub.demo.service;

import com.project.ServiceHub.demo.dao.ApplicationRepository;
import com.project.ServiceHub.demo.entity.Application;
import com.project.ServiceHub.demo.entity.Task;
import com.project.ServiceHub.demo.entity.User;
import com.project.ServiceHub.demo.enums.ApplicationStatus;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationServiceImpl implements ApplicationService{
    
    private final ApplicationRepository applicationRepository;
    private final UserService userService;

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return userService.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("Authenticated user not found"));
    }

    private void checkTaskOwner(Application application) {
        if (application.getTask().getOwner().getId() != getCurrentUser().getId()) {
            throw new AccessDeniedException("Only the task owner can manage its applications");
        }
    }

    public ApplicationServiceImpl(ApplicationRepository applicationRepository, UserService userService) {
        this.applicationRepository = applicationRepository;
        this.userService = userService;
    }

    @Override
    public Application findById(long id) {
        Optional<Application> result = applicationRepository.findById(id);

        Application application =null;
        if(result.isPresent()){
            application = result.get();
        }else{
            throw new RuntimeException("Can't find application Id - " + id);
        }
        return application;
    }

    @Override
    public List<Application> findByApplicantId(long applicantId) {
        return applicationRepository.findByApplicant_Id(applicantId);
    }

    @Override
    public Application save(String message, Task task) {
        Application application = new Application();
        application.setCreatedAt(LocalDateTime.now());
        application.setMessage(message);
        application.setStatus(ApplicationStatus.PENDING);
        application.setTask(task);
        application.setApplicant(getCurrentUser());
        return applicationRepository.save(application);
    }


    @Override
    public void acceptApplication(long id) {
        Application application = findById(id);
        checkTaskOwner(application);
        application.setStatus(ApplicationStatus.ACCEPTED);
        applicationRepository.save(application);
    }

    @Override
    public void rejectApplication(long id) {
        Application application = findById(id);
        checkTaskOwner(application);
        application.setStatus(ApplicationStatus.REJECTED);
        applicationRepository.save(application);
    }

    @Override
    public void withdrawApplication(long id) {
        Application application = findById(id);

        if (application.getApplicant().getId() != getCurrentUser().getId()) {
            throw new AccessDeniedException("You can only withdraw your own application");
        }

        application.setStatus(ApplicationStatus.WITHDRAWN);
        applicationRepository.save(application);
    }
}
