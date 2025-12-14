package com.rafi.fusecode.dto;

import java.util.List;

public class TaskListResponse {
    private List<TasksResponseDTO> items;
    private int total;

    public TaskListResponse(List<TasksResponseDTO> items) {
        this.items = items;
        this.total = items.size();
    }

    public List<TasksResponseDTO> getItems() {
        return items;
    }

    public void setItems(List<TasksResponseDTO> items) {
        this.items = items;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
}