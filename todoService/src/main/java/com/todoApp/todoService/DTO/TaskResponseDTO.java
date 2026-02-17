package com.todoApp.todoService.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "Response object representing a task")
@Data
public class TaskResponseDTO {

    @Schema(
            description = "ID of the user who owns the task",
            example = "1"
    )
    private Long userId;

    @Schema(
            description = "Task title",
            example = "Finish Spring Boot Project"
    )
    private String title;

    @Schema(
            description = "Detailed task information"
    )
    private TaskDetailsDTO taskDetails;
}
