package com.todoApp.todoService.DTO;

import com.todoApp.todoService.enums.Priority;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Schema(description = "Detailed information about the task")
@Data
public class TaskDetailsDTO {

    @Schema(
            description = "Task description",
            example = "Complete Swagger documentation and JWT security integration")
    @NotBlank(message = "Task description is required")
    private String description;

    @Schema(
            description = "Task creation date",
            example = "2026-02-10T12:30:00")
    private Date created_at;

    @Schema(
            description = "Task priority level",
            example = "HIGH")
    @NotNull(message = "Task priority is required")
    private Priority priority;

    @Schema(
            description = "Task status (true = completed, false = pending)",
            example = "false")
    @NotNull(message = "Task status is required")
    private Boolean status;
}
