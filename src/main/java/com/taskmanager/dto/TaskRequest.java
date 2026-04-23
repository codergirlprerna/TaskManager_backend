package com.taskmanager.dto;

import com.taskmanager.entity.Task.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskRequest {
    @NotBlank private String title;
    private String description;
    private TaskStatus status;
}