package com.rafi.fusecode.controller;

import com.rafi.fusecode.dto.TaskListResponse;
import com.rafi.fusecode.dto.TasksRequestDTO;
import com.rafi.fusecode.dto.TasksResponseDTO;
import com.rafi.fusecode.exception.UserNotFoundException;
import com.rafi.fusecode.model.TaskPriority;
import com.rafi.fusecode.model.TaskStatus;
import com.rafi.fusecode.model.Users;
import com.rafi.fusecode.repository.UserRepository;
import com.rafi.fusecode.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;
    private final UserRepository userRepository;

    public TaskController(TaskService taskService, UserRepository userRepository) {
        this.taskService = taskService;
        this.userRepository = userRepository;
    }

    private UUID getCurrentUserId() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new RuntimeException("User not authenticated");
        }

        String email = authentication.getName();
        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException());
        return user.getId();
    }

    @PostMapping
    public ResponseEntity<TasksResponseDTO> createTask(@Valid @RequestBody TasksRequestDTO dto) {
        UUID userId = getCurrentUserId();
        TasksResponseDTO response = taskService.createTask(dto, userId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<?> getTasks(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String priority) {

        UUID userId = getCurrentUserId();

        TaskStatus taskStatus = status != null ? TaskStatus.valueOf(status.toUpperCase()) : null;
        TaskPriority taskPriority = priority != null ? TaskPriority.valueOf(priority.toUpperCase()) : null;

        List<TasksResponseDTO> tasks = taskService.getTasks(
                userId,
                taskStatus,
                taskPriority
        );

        return ResponseEntity.ok().body(new TaskListResponse(tasks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TasksResponseDTO> getTaskById(@PathVariable Long id) {
        UUID userId = getCurrentUserId();
        TasksResponseDTO task = taskService.getTaskById(id, userId);
        return ResponseEntity.ok().body(task);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TasksResponseDTO> updateTask(@PathVariable Long id, @RequestBody TasksRequestDTO dto) {
        UUID userId = getCurrentUserId();
        TasksResponseDTO updated = taskService.updateTask(id, dto, userId);
        return ResponseEntity.ok().body(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        UUID userId = getCurrentUserId();
        taskService.deleteTask(id, userId);
        return ResponseEntity.noContent().build();
    }
}
