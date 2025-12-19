package com.gildin.test_api.service;

import com.gildin.test_api.entity.Task;
import com.gildin.test_api.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository TaskRepository;

    public Task updateTask(Long id, Task taskDetails) {
        Task task = TaskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setTaskStatus(taskDetails.getTaskStatus());
        task.setStartTime(taskDetails.getStartTime());
        task.setEndTime(taskDetails.getEndTime());
        task.setProjectTask(taskDetails.getProjectTask());
        task.setUsersAssigned(taskDetails.getUsersAssigned());

        return TaskRepository.save(task);
    }

    public List<Task> getAllTasks() {
        return TaskRepository.findAll();
    }
    public Optional<Task> getTaskById(Long id) {
        return TaskRepository.findById(id);
    }
    public Task createTask(Task Task) {
        return TaskRepository.save(Task);
    }
    public void deleteTask(Long id) {
        Task Task = TaskRepository.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        TaskRepository.delete(Task);
    }
}
