package com.taskmanager.service;

import com.taskmanager.dto.TaskRequest;
import com.taskmanager.entity.*;
import com.taskmanager.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service @RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    private User getUser(String email) {
        return userRepo.findByEmail(email).orElseThrow();
    }

    public List<Task> getTasks(String email) {
        return taskRepo.findByUserId(getUser(email).getId());
    }

    public Task createTask(TaskRequest req, String email) {
        var task = Task.builder()
                .title(req.getTitle())
                .description(req.getDescription())
                .status(req.getStatus() != null ? req.getStatus() : Task.TaskStatus.PENDING)
                .user(getUser(email))
                .build();
        return taskRepo.save(task);
    }

    public Task updateTask(Long id, TaskRequest req, String email) {
        var task = taskRepo.findById(id).orElseThrow();
        if (!task.getUser().getEmail().equals(email))
            throw new RuntimeException("Unauthorized");
        if (req.getTitle() != null) task.setTitle(req.getTitle());
        if (req.getDescription() != null) task.setDescription(req.getDescription());
        if (req.getStatus() != null) task.setStatus(req.getStatus());
        return taskRepo.save(task);
    }

    public void deleteTask(Long id, String email) {
        var task = taskRepo.findById(id).orElseThrow();
        if (!task.getUser().getEmail().equals(email))
            throw new RuntimeException("Unauthorized");
        taskRepo.delete(task);
    }
}