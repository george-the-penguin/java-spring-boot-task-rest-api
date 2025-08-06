package dev.georgethepenguin.task.api.controller;

import dev.georgethepenguin.task.api.dto.TaskDto;
import dev.georgethepenguin.task.api.mapper.TaskMapper;
import dev.georgethepenguin.task.api.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskRestController {

    private final TaskMapper taskMapper;
    private final TaskService taskService;


    @Autowired
    public TaskRestController(TaskMapper taskMapper, TaskService taskService) {
        this.taskMapper = taskMapper;
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity<TaskDto> create(@RequestBody TaskDto taskDto) {
        return ResponseEntity.ok(taskMapper.toDto(taskService.create(taskMapper.toEntity(taskDto))));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<TaskDto> findById(@PathVariable String uuid) {
        return taskService
                .findById(uuid)
                .map(taskMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<TaskDto>> findAll() {
        return ResponseEntity.ok(taskService.findAll().stream().map(taskMapper::toDto).toList());
    }

    @PutMapping
    public ResponseEntity<TaskDto> update(@RequestBody TaskDto taskDto) {
        return ResponseEntity.ok(taskMapper.toDto(taskService.update(taskMapper.toEntity(taskDto))));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> delete(@PathVariable String uuid) {
        taskService.deleteById(uuid);
        return ResponseEntity.noContent().build();
    }
}
