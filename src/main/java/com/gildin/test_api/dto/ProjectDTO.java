package com.gildin.test_api.dto;

import com.gildin.test_api.utils.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class ProjectDTO {
    private Long id;
    private String name;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private Status projectStatus;
    private List<Long> projectTasksIds;

    public ProjectDTO() {
    }

    public ProjectDTO(Long id, String name, String description, LocalDate startDate, LocalDate endDate, Status projectStatus, List<Long> projectTasksIds) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.startDate = startDate;
        this.endDate = endDate;
        this.projectStatus = projectStatus;
        this.projectTasksIds = projectTasksIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Status getProjectStatus() {
        return projectStatus;
    }

    public void setProjectStatus(Status projectStatus) {
        this.projectStatus = projectStatus;
    }

    public List<Long> getProjectTasksIds() {
        return projectTasksIds;
    }

    public void setProjectTasksIds(List<Long> projectTasksIds) {
        this.projectTasksIds = projectTasksIds;
    }
}
