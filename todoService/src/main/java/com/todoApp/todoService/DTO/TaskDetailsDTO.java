package com.todoApp.todoService.DTO;

import com.todoApp.todoService.enums.Priority;
import lombok.Data;

import java.util.Date;
@Data
public class TaskDetailsDTO {

    private String description;
    private Date created_at;
    private Priority priority;
    private Boolean status;
}
