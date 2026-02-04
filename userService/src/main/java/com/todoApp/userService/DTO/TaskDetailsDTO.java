package com.todoApp.userService.DTO;

import com.todoApp.userService.enums.Priority;
import lombok.Data;

import java.util.Date;
@Data
public class TaskDetailsDTO {
    private String description;
    private Date created_at;
    private Priority priority;
    private Boolean status;
}
