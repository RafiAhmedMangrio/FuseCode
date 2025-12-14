package com.rafi.fusecode.model;

import com.fasterxml.jackson.annotation.JsonCreator;

import javax.persistence.Enumerated;

public enum TaskPriority {
    LOW,
    MEDIUM,
    HIGH;

    @JsonCreator
    public static TaskStatus from(String value) {
        return TaskStatus.valueOf(value.toUpperCase());
    }
}
