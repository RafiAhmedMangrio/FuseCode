package com.rafi.fusecode.mapper;

import com.rafi.fusecode.dto.TasksRequestDTO;
import com.rafi.fusecode.dto.TasksResponseDTO;
import com.rafi.fusecode.model.Tasks;

import java.time.LocalDateTime;
import java.time.ZoneId;

public class TasksMapper {

    public static TasksResponseDTO toDTO(Tasks task) {
        TasksResponseDTO dto = new TasksResponseDTO();
        dto.setId(task.getId().toString());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus() != null ? task.getStatus().name() : null);
        dto.setPriority(task.getPriority() != null ? task.getPriority().name() : null);
        dto.setDueDate(task.getDueDate() != null ? task.getDueDate().toString() : null);
        dto.setCreatedAt(task.getCreatedAt().toString());
        dto.setUpdatedAt(task.getUpdatedAt().toString());
        return dto;
    }

    public static Tasks toModel(TasksRequestDTO dto) {
        Tasks task = new Tasks();
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : null);
        task.setPriority(dto.getPriority() != null ? dto.getPriority() : null);
        if (dto.getDueDate() != null) {
            task.setDueDate(LocalDateTime.ofInstant(dto.getDueDate(), ZoneId.systemDefault()));
        }

        return task;
    }

    public static void updateModel(Tasks task, TasksRequestDTO dto) {
        if (dto.getTitle() != null) task.setTitle(dto.getTitle());
        if (dto.getDescription() != null) task.setDescription(dto.getDescription());
        if (dto.getStatus() != null) task.setStatus(dto.getStatus());
        if (dto.getPriority() != null) task.setPriority(dto.getPriority());
        if (dto.getDueDate() != null) {
            task.setDueDate(LocalDateTime.ofInstant(dto.getDueDate(), ZoneId.systemDefault()));
        }
    }

}
