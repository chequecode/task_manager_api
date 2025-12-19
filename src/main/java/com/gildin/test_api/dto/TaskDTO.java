package com.gildin.test_api.dto;

import com.gildin.test_api.utils.Status;

import java.time.LocalDate;
import java.time.LocalDate;
import java.util.List;

public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private Status taskStatus;
    private LocalDate startTime;
    private LocalDate endTime;
    private Long projectTaskId;
    private List<Long> usersAssignedIds;

    public TaskDTO() {
    }

    public TaskDTO(Long id, String title, String description, Status taskStatus, LocalDate startTime, LocalDate endTime, Long projectTaskId, List<Long> usersAssignedIds) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.taskStatus = taskStatus;
        this.startTime = startTime;
        this.endTime = endTime;
        this.projectTaskId = projectTaskId;
        this.usersAssignedIds = usersAssignedIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(Status taskStatus) {
        this.taskStatus = taskStatus;
    }

    public LocalDate getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDate startTime) {
        this.startTime = startTime;
    }

    public LocalDate getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }

    public Long getProjectTaskId() {
        return projectTaskId;
    }

    public void setProjectTaskId(Long projectTaskId) {
        this.projectTaskId = projectTaskId;
    }

    public List<Long> getUsersAssignedIds() {
        return usersAssignedIds;
    }

    public void setUsersAssignedIds(List<Long> usersAssignedIds) {
        this.usersAssignedIds = usersAssignedIds;
    }
}
