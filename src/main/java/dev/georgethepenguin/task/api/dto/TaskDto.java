package dev.georgethepenguin.task.api.dto;

import java.io.Serializable;

public record TaskDto(
        String id,
        String name,
        String description,
        String dueDate,
        String priority,
        boolean completed
) implements Serializable {
}
