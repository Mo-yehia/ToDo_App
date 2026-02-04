package com.todoApp.todoService.service;

import com.todoApp.todoService.DTO.TaskDTO;
import com.todoApp.todoService.DTO.TaskDetailsDTO;
import com.todoApp.todoService.entity.TaskDetailsEntity;
import com.todoApp.todoService.entity.TaskEntity;
import com.todoApp.todoService.mapper.TaskMapper;
import com.todoApp.todoService.repositroy.TaskRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    private TaskRepo taskRepo;

    @Autowired
    private TaskMapper taskMapper;


    public Page<TaskDTO> getAllTasks(Pageable pageable) {
        return taskRepo.findAll(pageable)
                .map(taskMapper::toDTO);
    }

    public Page<TaskDTO> getTasksByUserId(Long userId, Pageable pageable) {
        return taskRepo.findByUserId(userId, pageable)
                .map(taskMapper::toDTO);
    }


    public Optional<TaskDTO> findTaskByTitle(String taskTitle) {
        return taskRepo.findByTitle(taskTitle)
                .map(taskMapper::toDTO);
    }

    public TaskDTO addTask(TaskDTO dto) {
        TaskEntity entity = taskMapper.toEntity(dto);
        TaskEntity savedEntity = taskRepo.save(entity);
        return taskMapper.toDTO(savedEntity);
    }


    @Transactional
    public TaskDTO updateTaskById(Long taskId, TaskDTO updatedTask) {

        TaskEntity existingTask = taskRepo.findById(taskId)
                .orElseThrow(() ->
                        new RuntimeException("Task with ID " + taskId + " not found")
                );

        // Update Task fields
        if (updatedTask.getTitle() != null) {
            existingTask.setTitle(updatedTask.getTitle());
        }

        if (updatedTask.getUserId() != null) {
            existingTask.setUserId(updatedTask.getUserId());
        }

        // Update TaskDetails
        if (updatedTask.getTaskDetails() != null) {

            TaskDetailsDTO dto = updatedTask.getTaskDetails();
            TaskDetailsEntity entity = existingTask.getTaskDetails();

            if (entity == null) {
                entity = new TaskDetailsEntity();
                entity.setTask(existingTask);
                existingTask.setTaskDetails(entity);
            }

            if (dto.getDescription() != null) {
                entity.setDescription(dto.getDescription());
            }

            if (dto.getPriority() != null) {
                entity.setPriority(dto.getPriority());
            }

            if (dto.getStatus() != null) {
                entity.setStatus(dto.getStatus());
            }

        }

        return taskMapper.toDTO(taskRepo.save(existingTask));
    }

    public boolean deleteTaskById(Long id) {
        if (taskRepo.existsById(id)) {
            taskRepo.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public void deleteAllTasks(){
        taskRepo.deleteAll();
    }

}
