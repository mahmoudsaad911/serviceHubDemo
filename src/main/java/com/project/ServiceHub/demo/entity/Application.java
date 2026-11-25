package com.project.ServiceHub.demo.entity;

import com.project.ServiceHub.demo.enums.ApplicationStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "application")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    private String message;

    @Enumerated(EnumType.STRING)
    ApplicationStatus status;

    LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "applicant_id", nullable = false)
    private User applicant;

    @ManyToOne
    @JoinColumn(name = "task_id", nullable = false)
    private Task task;



    // Constructors
    public Application(){}

    public Application(long id, String message, ApplicationStatus status, LocalDateTime createdAt, User applicant, Task task) {
        this.id = id;
        this.message = message;
        this.status = status;
        this.createdAt = createdAt;
        this.applicant = applicant;
        this.task = task;
    }

    // getters and setters

    public User getApplicant() {
        return applicant;
    }

    public void setApplicant(User applicant) {

        this.applicant = applicant;
    }


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    // toString method


    @Override
    public String toString() {
        return "Application{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", applicant=" + applicant +
                '}';
    }
}
