package com.todoApp.todoService.mapper;

import com.todoApp.todoService.DTO.TaskDTO;
import com.todoApp.todoService.DTO.TaskDetailsDTO;
import com.todoApp.todoService.entity.TaskDetailsEntity;
import com.todoApp.todoService.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    // Entity -> DTO
    public TaskDTO toDTO(TaskEntity entity) {

        TaskDTO dto = new TaskDTO();
        dto.setTitle(entity.getTitle());
        dto.setUserId(entity.getUserId());

        if (entity.getTaskDetails() != null) {
            TaskDetailsDTO detailsDTO = new TaskDetailsDTO();
            detailsDTO.setDescription(entity.getTaskDetails().getDescription());
            detailsDTO.setPriority(entity.getTaskDetails().getPriority());
            detailsDTO.setStatus(entity.getTaskDetails().getStatus());
            detailsDTO.setCreated_at(entity.getTaskDetails().getCreated_at());

            dto.setTaskDetails(detailsDTO);
        }

        return dto;
    }

    // DTO -> Entity (للـ Create)
    public TaskEntity toEntity(TaskDTO dto) {

        TaskEntity entity = new TaskEntity();
        entity.setTitle(dto.getTitle());
        entity.setUserId(dto.getUserId());

        if (dto.getTaskDetails() != null) {
            TaskDetailsEntity details = new TaskDetailsEntity();
            details.setDescription(dto.getTaskDetails().getDescription());
            details.setPriority(dto.getTaskDetails().getPriority());
            details.setStatus(dto.getTaskDetails().getStatus());

            details.setTask(entity);
            entity.setTaskDetails(details);
        }

        return entity;
    }

}
