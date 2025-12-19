package com.gildin.test_api.controller;

import com.gildin.test_api.dto.TaskDTO;
import com.gildin.test_api.entity.Project;
import com.gildin.test_api.entity.Task;
import com.gildin.test_api.entity.User;
import com.gildin.test_api.repository.ProjectRepository;
import com.gildin.test_api.repository.UserRepository;
import com.gildin.test_api.service.TaskService;
import com.gildin.test_api.utils.ErrorMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @PostMapping
    public ResponseEntity<Object> createTask(@RequestBody TaskDTO taskDTO) {
        try {
            Task createdTask = taskService.createTask(convertToEntity(taskDTO));
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(createdTask));
        } catch (DataIntegrityViolationException e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
        } catch (Exception e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTaskById(@PathVariable Long id) {
        Optional<Task> Task = taskService.getTaskById(id);
        return Task.map(this::convertToDTO).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<TaskDTO> getAllTasks() {
        return taskService.getAllTasks().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO) {
        try {
            Task taskDetails = convertToEntity(taskDTO);
            taskDetails.setId(id);
            Task updatedTask = taskService.updateTask(id, taskDetails);
            return ResponseEntity.ok(convertToDTO(updatedTask));
        } catch (DataIntegrityViolationException e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
        } catch (RuntimeException e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
        } catch (Exception e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    private Task convertToEntity(TaskDTO taskDTO) {
        Task task = new Task();
        task.setId(taskDTO.getId());
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setTaskStatus(taskDTO.getTaskStatus());
        task.setStartTime(taskDTO.getStartTime());
        task.setEndTime(taskDTO.getEndTime());
        task.setProjectTask(projectRepository.findById(taskDTO.getProjectTaskId()).orElseThrow(() -> new RuntimeException("avtor ne naiden")));
        if (taskDTO.getUsersAssignedIds() != null) {
            List<User> usersAssigned = taskDTO.getUsersAssignedIds().stream()
                    .map(id -> userRepository.findById(id).orElseThrow(() -> new RuntimeException("post ne naiden")))
                    .collect(Collectors.toList());
            task.setUsersAssigned(usersAssigned);
        }
        return task;
    }

    private TaskDTO convertToDTO(Task task) {
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setDescription(task.getDescription());
        taskDTO.setTaskStatus(task.getTaskStatus());
        taskDTO.setStartTime(task.getStartTime());
        taskDTO.setEndTime(task.getEndTime());
        taskDTO.setProjectTaskId(task.getProjectTask().getId());
        if (task.getUsersAssigned() != null) {
            taskDTO.setUsersAssignedIds(task.getUsersAssigned().stream().map(User::getId).collect(Collectors.toList()));
        }
        return taskDTO;
    }
}
