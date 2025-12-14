package com.rafi.fusecode.dto;

import com.rafi.fusecode.model.TaskPriority;
import com.rafi.fusecode.model.TaskStatus;

import javax.validation.constraints.Future;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.Instant;

public class TasksRequestDTO {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;
    @NotNull(message = "Status is required")
    private TaskStatus status;

    private TaskPriority priority;

    @Future(message = "Due date must be in the future")
    private Instant dueDate;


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

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public TaskPriority getPriority() {
        return priority;
    }

    public void setPriority(TaskPriority priority) {
        this.priority = priority;
    }

    public Instant getDueDate() {
        return dueDate;
    }

    public void setDueDate(Instant dueDate) {
        this.dueDate = dueDate;
    }
}
