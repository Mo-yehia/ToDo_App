package com.todoApp.userService.DTO;

import lombok.Data;

@Data
public class TaskDTO {
    private String title;
    private Long userId;
    private TaskDetailsDTO taskDetails;
}