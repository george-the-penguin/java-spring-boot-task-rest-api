package dev.georgethepenguin.task.api.mapper;

import dev.georgethepenguin.task.api.dto.TaskDto;
import dev.georgethepenguin.task.api.model.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    TaskDto toDto(Task task);

    Task toEntity(TaskDto dto);
}
