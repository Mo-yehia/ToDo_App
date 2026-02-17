package com.todoApp.todoService.controller;

import com.todoApp.todoService.DTO.CreateTaskRequest;
import com.todoApp.todoService.DTO.TaskResponseDTO;
import com.todoApp.todoService.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Tasks", description = "Task management APIs")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    public Long currentUserId() {
        return Long.parseLong(
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getPrincipal()
                        .toString()
        );
    }


//====================================================================================================================
    @Operation(
            summary = "Get all tasks for the authenticated user",
            description = "Returns paginated list of tasks for the logged-in user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Tasks retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @GetMapping
    public ResponseEntity<Page<TaskResponseDTO>> getTasks(
            @Parameter(description = "Page number", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                taskService.getTasksByUserId(currentUserId(), pageable)
        );
    }

//====================================================================================================================

    @Operation(
            summary = "Search tasks by title",
            description = "Search tasks for the authenticated user using task title"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Search completed"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @GetMapping("/search")
    public ResponseEntity<Page<TaskResponseDTO>> searchTasks(

            @Parameter(description = "Task title keyword", example = "Spring")
            @RequestParam String title,

            @Parameter(description = "Page number", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Page size", example = "10")
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(
                taskService.searchTasks(title, currentUserId(), pageable)
        );
    }

//====================================================================================================================

    @Operation(
            summary = "Create new task",
            description = "Create a new task for the authenticated user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Task created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request body"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @PostMapping
    public ResponseEntity<TaskResponseDTO> addTask(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Task creation request",
                    required = true
            )
            @RequestBody @Valid CreateTaskRequest req
    ) {
        TaskResponseDTO saved = taskService.addTask(req, currentUserId());
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

//====================================================================================================================

    @Operation(
            summary = "Update existing task",
            description = "Update task details by task ID for the authenticated user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Task updated successfully"),
            @ApiResponse(responseCode = "404", description = "Task not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(

            @Parameter(description = "Task ID", example = "5")
            @PathVariable Long id,

            @RequestBody @Valid CreateTaskRequest req
    ) {
        TaskResponseDTO updated = taskService.updateTaskById(id, req, currentUserId());
        return ResponseEntity.ok(updated);
    }

//====================================================================================================================

    @Operation(
            summary = "Delete task",
            description = "Delete task by ID for the authenticated user"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Task deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Task not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(

            @Parameter(description = "Task ID", example = "5")
            @PathVariable Long id
    ) {
        taskService.deleteTaskById(id, currentUserId());
        return ResponseEntity.noContent().build();
    }


}
