package com.todoApp.todoService.service;

import com.todoApp.todoService.DTO.CreateTaskRequest;
import com.todoApp.todoService.DTO.TaskResponseDTO;
import com.todoApp.todoService.entity.TaskEntity;
import com.todoApp.todoService.exceptions.ResourceNotFoundException;
import com.todoApp.todoService.mapper.TaskMapper;
import com.todoApp.todoService.repositroy.TaskRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
public class TaskService {
    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private TaskMapper taskMapper;


    public Page<TaskResponseDTO> getTasksByUserId(Long userId, Pageable pageable) {
        return taskRepo.findByUserId(userId, pageable)
                .map(taskMapper::toResponseDTO);
    }

    public Page<TaskResponseDTO> searchTasks(String title, Long userId, Pageable pageable) {
        return taskRepo.findByTitleContainingAndUserId(title, userId, pageable)
                .map(taskMapper::toResponseDTO);
    }

    public TaskResponseDTO addTask(CreateTaskRequest createTaskRequest, Long userId) {
        TaskEntity entity = taskMapper.toEntity(createTaskRequest);
        entity.setUserId(userId);
        TaskEntity saved = taskRepo.save(entity);
        return taskMapper.toResponseDTO(saved);
    }

    @Transactional
    public TaskResponseDTO updateTaskById(Long taskId, CreateTaskRequest updatedTask, Long userId) {
        TaskEntity existingTask = taskRepo.findByIdAndUserId(taskId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));

        taskMapper.updateEntityFromDTO(existingTask, updatedTask);

        TaskEntity saved = taskRepo.save(existingTask);
        return taskMapper.toResponseDTO(saved);
    }

    public void deleteTaskById(Long taskId, Long userId) {
        TaskEntity existingTask = taskRepo.findByIdAndUserId(taskId, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found"));
        taskRepo.delete(existingTask);
    }

}
