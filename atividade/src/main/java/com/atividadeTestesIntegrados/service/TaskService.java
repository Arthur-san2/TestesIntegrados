package com.atividadeTestesIntegrados.service;

import com.atividadeTestesIntegrados.model.Task;
import com.atividadeTestesIntegrados.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    private final TaskRepository repository;

    public TaskService(TaskRepository repository) {
        this.repository = repository;
    }

    public Task createTask(Task task) {
        if (task == null || !StringUtils.hasText(task.getTitle())) {
            throw new IllegalArgumentException("Title cannot be null or empty");
        }
        task.setCompleted(false);
        return repository.save(task);
    }

    public List<Task> getAll() {
        return repository.findAll();
    }

    public Optional<Task> getById(Long id) {
        return repository.findById(id);
    }
}