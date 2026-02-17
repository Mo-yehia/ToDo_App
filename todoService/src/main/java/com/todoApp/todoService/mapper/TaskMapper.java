package com.todoApp.todoService.mapper;

import com.todoApp.todoService.DTO.CreateTaskRequest;
import com.todoApp.todoService.DTO.TaskDetailsDTO;
import com.todoApp.todoService.DTO.TaskResponseDTO;
import com.todoApp.todoService.entity.TaskDetailsEntity;
import com.todoApp.todoService.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    // Entity -> Response DTO
    public TaskResponseDTO toResponseDTO(TaskEntity entity) {
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.setUserId(entity.getUserId());
        dto.setTitle(entity.getTitle());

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

    // CreateRequest -> Entity
    public TaskEntity toEntity(CreateTaskRequest dto) {
        TaskEntity entity = new TaskEntity();
        entity.setTitle(dto.getTitle());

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

    // Update Entity from DTO
    public void updateEntityFromDTO(TaskEntity entity, CreateTaskRequest dto) {
        if (dto.getTitle() != null) {
            entity.setTitle(dto.getTitle());
        }

        if (dto.getTaskDetails() != null) {
            TaskDetailsDTO dtoDetails = dto.getTaskDetails();
            TaskDetailsEntity entityDetails = entity.getTaskDetails();

            if (entityDetails == null) {
                entityDetails = new TaskDetailsEntity();
                entityDetails.setTask(entity);
                entity.setTaskDetails(entityDetails);
            }

            if (dtoDetails.getDescription() != null) entityDetails.setDescription(dtoDetails.getDescription());
            if (dtoDetails.getPriority() != null) entityDetails.setPriority(dtoDetails.getPriority());
            if (dtoDetails.getStatus() != null) entityDetails.setStatus(dtoDetails.getStatus());
        }
    }
}
