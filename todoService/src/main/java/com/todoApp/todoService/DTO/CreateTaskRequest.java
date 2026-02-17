package com.todoApp.todoService.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
@Schema(description = "Request object for creating a new task")
@Data
public class CreateTaskRequest {

    @Schema(
            description = "Task title",
            example = "Finish Spring Boot Project")
    @NotBlank(message = "Task title is required")
    private String title;

    @Schema(description = "Task details object")
    @Valid
    @NotNull(message = "Task details are required")
    private TaskDetailsDTO taskDetails;

}