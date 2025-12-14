package com.rafi.fusecode.service;

import com.rafi.fusecode.dto.TasksRequestDTO;
import com.rafi.fusecode.dto.TasksResponseDTO;
import com.rafi.fusecode.exception.TaskNotFoundException;
import com.rafi.fusecode.exception.UserNotFoundException;
import com.rafi.fusecode.mapper.TasksMapper;
import com.rafi.fusecode.model.TaskPriority;
import com.rafi.fusecode.model.TaskStatus;
import com.rafi.fusecode.model.Tasks;
import com.rafi.fusecode.model.Users;
import com.rafi.fusecode.repository.TaskRepository;
import com.rafi.fusecode.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    public TasksResponseDTO createTask(TasksRequestDTO dto, UUID userId) {
        Tasks task = TasksMapper.toModel(dto);
        Users user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException());
        task.setUser(user);
        Tasks saved = taskRepository.save(task);
        return TasksMapper.toDTO(saved);
    }

    public List<TasksResponseDTO> getTasks(UUID userId, TaskStatus status, TaskPriority priority) {
        List<Tasks> tasks = taskRepository.findByUser_Id(userId);

        return tasks.stream()
                .filter(t -> status == null || t.getStatus() == status)
                .filter(t -> priority == null || t.getPriority() == priority)
                .map(TasksMapper::toDTO)
                .collect(Collectors.toList());
    }

    public TasksResponseDTO getTaskById(Long id, UUID userId) {
        Tasks task = taskRepository.findById(id)
                .filter(t -> t.getUser().getId().equals(userId))
                .orElseThrow(() -> new TaskNotFoundException(id));
        return TasksMapper.toDTO(task);
    }

    public TasksResponseDTO updateTask(Long id, TasksRequestDTO dto, UUID userId) {
        Tasks task = taskRepository.findById(id)
                .filter(t -> t.getUser().getId().equals(userId))
                .orElseThrow(() -> new TaskNotFoundException(id));

        TasksMapper.updateModel(task, dto);
        Tasks updated = taskRepository.save(task);
        return TasksMapper.toDTO(updated);
    }

    public void deleteTask(Long id, UUID userId) {
        Tasks task = taskRepository.findById(id)
                .filter(t -> t.getUser().getId().equals(userId))
                .orElseThrow(() -> new TaskNotFoundException(id));
        taskRepository.delete(task);
    }
}
