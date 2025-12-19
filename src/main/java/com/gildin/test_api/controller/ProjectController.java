package com.gildin.test_api.controller;

import com.gildin.test_api.dto.ProjectDTO;
import com.gildin.test_api.entity.Project;
import com.gildin.test_api.entity.Task;
import com.gildin.test_api.repository.TaskRepository;
import com.gildin.test_api.service.ProjectService;
import com.gildin.test_api.utils.ErrorMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/projects")
public class ProjectController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectService ProjectService;

    @PostMapping
    public ResponseEntity<Object> createProject(@RequestBody ProjectDTO projectDTO) {
        try {
            Project createdProject = ProjectService.createProject(convertToEntity(projectDTO));
            return ResponseEntity.status(HttpStatus.CREATED).body(convertToDTO(createdProject));
        } catch (DataIntegrityViolationException e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
        } catch (Exception e) {
            ErrorMessage errorMessage = new ErrorMessage(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorMessage);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProjectDTO> getProjectById(@PathVariable Long id) {
        Optional<Project> Project = ProjectService.getProjectById(id);
        return Project.map(this::convertToDTO).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<ProjectDTO> getAllProjects() {
        return ProjectService.getAllProjects().stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Object> updateProject(@PathVariable Long id, @RequestBody ProjectDTO projectDTO) {
        try {
            Project projectDetails = convertToEntity(projectDTO);
            projectDetails.setId(id);
            Project updatedProject = ProjectService.updateProject(id, projectDetails);
            return ResponseEntity.ok(convertToDTO(updatedProject));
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
    public ResponseEntity<Void> deleteProject(@PathVariable Long id) {
        ProjectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }

    private Project convertToEntity(ProjectDTO projectDTO) {
        Project project = new Project();
        project.setId(projectDTO.getId());
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());
        project.setStartDate(projectDTO.getStartDate());
        project.setEndDate(projectDTO.getEndDate());
        project.setProjectStatus(projectDTO.getProjectStatus());

        if (projectDTO.getProjectTasksIds() != null) {
            List<Task> userTasks = projectDTO.getProjectTasksIds().stream()
                    .map(id -> taskRepository.findById(id).orElseThrow(() -> new RuntimeException("post ne naiden")))
                    .collect(Collectors.toList());
            project.setProjectTasks(userTasks);
        }
        return project;
    }

    private ProjectDTO convertToDTO(Project project) {
        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setId(project.getId());
        projectDTO.setName(project.getName());
        projectDTO.setDescription(project.getDescription());
        projectDTO.setStartDate(project.getStartDate());
        projectDTO.setEndDate(project.getEndDate());
        projectDTO.setProjectStatus(project.getProjectStatus());
        if (project.getProjectTasks() != null) {
            projectDTO.setProjectTasksIds(project.getProjectTasks().stream().map(Task::getId).collect(Collectors.toList()));
        }
        return projectDTO;
    }
}
