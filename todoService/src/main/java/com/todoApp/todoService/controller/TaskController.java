package com.todoApp.todoService.controller;

import com.todoApp.todoService.DTO.TaskDTO;
import com.todoApp.todoService.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

//    @GetMapping
//    public ResponseEntity<Page<TaskDTO>> getAllTasks(Pageable pageable) {
//        return ResponseEntity.ok(taskService.getAllTasks(pageable));
//    }

    @GetMapping
    public ResponseEntity<Page<TaskDTO>> getTasksByUser(
            @RequestParam Long userId,
            Pageable pageable
    ) {
        return ResponseEntity.ok(
                taskService.getTasksByUserId(userId, pageable)
        );
    }


    @GetMapping("/search")
    public ResponseEntity<Optional<TaskDTO>> getTaskByTitle(@RequestParam String title) {
        return ResponseEntity.ok(taskService.findTaskByTitle(title));
    }

    @PostMapping
    public ResponseEntity<TaskDTO> addTask(@RequestBody TaskDTO taskDTO) {
        TaskDTO savedTask = taskService.addTask(taskDTO);
        return ResponseEntity.ok(savedTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(
            @PathVariable Long id,
            @RequestBody TaskDTO taskDTO) {

        TaskDTO updatedTask = taskService.updateTaskById(id, taskDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        boolean deleted = taskService.deleteTaskById(id);
        if (deleted) {
            return ResponseEntity.ok("Task deleted successfully.");
        } else {
            return ResponseEntity.status(404).body("Task not found.");
        }
    }

    @DeleteMapping("/all")
    public ResponseEntity<String> deleteAllTasks() {
        taskService.deleteAllTasks();
        return ResponseEntity.ok("All tasks deleted successfully.");
    }
}
