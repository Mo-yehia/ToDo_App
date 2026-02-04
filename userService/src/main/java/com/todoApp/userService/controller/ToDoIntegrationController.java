package com.todoApp.userService.controller;

import com.todoApp.userService.DTO.PageResponse;
import com.todoApp.userService.DTO.TaskDTO;
import com.todoApp.userService.entity.UserEntity;
import com.todoApp.userService.service.AuthService;
import com.todoApp.userService.service.ToDoIntegrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users/tasks")
@RequiredArgsConstructor
public class ToDoIntegrationController {
    private final ToDoIntegrationService toDoIntegrationService;
    private final AuthService authService;

    @GetMapping
    public ResponseEntity<Page<TaskDTO>> getAllTasks(
            @RequestHeader("Authorization") String authHeader,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        UserEntity user = authService.getAuthenticatedUser(authHeader);

        PageResponse<TaskDTO> response =
                toDoIntegrationService.getAllTasksByUserId(
                        user.getId(), page, size
                );

        Page<TaskDTO> tasksPage = new PageImpl<>(
                response.getContent(),
                PageRequest.of(response.getNumber(), response.getSize()),
                response.getTotalElements()
        );

        return ResponseEntity.ok(tasksPage);
    }

    @GetMapping("/search")
    public ResponseEntity<TaskDTO> getTaskByTitle(
            @RequestParam String title,
            @RequestHeader("Authorization") String authHeader
    ) {
        authService.getAuthenticatedUser(authHeader);

        TaskDTO task = toDoIntegrationService.getTaskByTitle(title);

        if (task == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(task);
    }


    @PostMapping
    public ResponseEntity<TaskDTO> addTask(
            @RequestBody TaskDTO taskDTO,
            @RequestHeader("Authorization") String authHeader
    ) {
        UserEntity user = authService.getAuthenticatedUser(authHeader);

        taskDTO.setUserId(user.getId());
        TaskDTO createdTask = toDoIntegrationService.addTask(taskDTO);

        return ResponseEntity.ok(createdTask);
    }


    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(
            @PathVariable Long id,
            @RequestBody TaskDTO taskDTO,
            @RequestHeader("Authorization") String authHeader
    ) {
        UserEntity user = authService.getAuthenticatedUser(authHeader);

        taskDTO.setUserId(user.getId());
        TaskDTO updatedTask =
                toDoIntegrationService.updateTaskById(id, taskDTO);

        return ResponseEntity.ok(updatedTask);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Long id,
            @RequestHeader("Authorization") String authHeader
    ) {
        authService.getAuthenticatedUser(authHeader);

        toDoIntegrationService.deleteTaskById(id);
        return ResponseEntity.ok("Task deleted successfully.");
    }

//    @DeleteMapping("/all")
//    public ResponseEntity<String> deleteAllTasks() {
//        taskIntegrationService.deleteAllTasks();
//        return ResponseEntity.ok("All tasks deleted successfully.");
//    }
}
