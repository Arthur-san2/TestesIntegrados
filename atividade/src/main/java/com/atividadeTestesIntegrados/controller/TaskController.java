package com.atividadeTestesIntegrados.controller;

import com.atividadeTestesIntegrados.model.Task;
import com.atividadeTestesIntegrados.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;

    public TaskController(TaskService service) {
        this.service = service;
    }

    @PostMapping("/")
    public ResponseEntity<Task> create(@RequestBody Task task) {
        Task saved = service.createTask(task);
        return ResponseEntity.ok(saved);
        // opcional: return ResponseEntity.created(URI.create("/api/tasks/" + saved.getId())).body(saved);
    }

    @GetMapping("/")
    public ResponseEntity<List<Task>> listAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
