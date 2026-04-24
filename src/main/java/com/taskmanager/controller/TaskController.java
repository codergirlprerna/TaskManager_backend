package com.taskmanager.controller;

import com.taskmanager.dto.TaskRequest;
import com.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/tasks") @RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<?> getTasks(Authentication auth) {
        return ResponseEntity.ok(taskService.getTasks(auth.getName()));
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody TaskRequest req, Authentication auth) {
        return ResponseEntity.ok(taskService.createTask(req, auth.getName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody TaskRequest req,
                                    Authentication auth) {
        return ResponseEntity.ok(taskService.updateTask(id, req, auth.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        taskService.deleteTask(id, auth.getName());
        return ResponseEntity.ok(Map.of("message", "Deleted"));
    }
}