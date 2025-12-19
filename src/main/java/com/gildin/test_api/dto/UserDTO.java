package com.gildin.test_api.dto;

import com.gildin.test_api.utils.Role;

import java.time.LocalDate;
import java.util.List;

public class UserDTO {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private LocalDate joinedDate;
    private List<Long> tasksAssignedIds;

    public UserDTO() {
    }

    public UserDTO(Long id, String name, String email, Role role, LocalDate joinedDate, List<Long> tasksAssignedIds) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.joinedDate = joinedDate;
        this.tasksAssignedIds = tasksAssignedIds;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDate getJoinedDate() {
        return joinedDate;
    }

    public void setJoinedDate(LocalDate joinedDate) {
        this.joinedDate = joinedDate;
    }

    public List<Long> getTasksAssignedIds() {
        return tasksAssignedIds;
    }

    public void setTasksAssignedIds(List<Long> tasksAssignedIds) {
        this.tasksAssignedIds = tasksAssignedIds;
    }
}
