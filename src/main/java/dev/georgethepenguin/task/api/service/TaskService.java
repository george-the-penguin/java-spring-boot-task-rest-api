package dev.georgethepenguin.task.api.service;

import dev.georgethepenguin.task.api.model.Task;
import dev.georgethepenguin.task.api.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public Task create(final Task task) {
        return taskRepository.save(task);
    }

    public Optional<Task> findById(final String uuid) {
        return taskRepository.findById(UUID.fromString(uuid));
    }

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task update(final Task task) {
        return taskRepository.save(task);
    }

    public void deleteById(final String uuid) {
        taskRepository.deleteById(UUID.fromString(uuid));
    }
}
