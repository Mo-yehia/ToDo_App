package com.todoApp.userService.DTO.request;

import com.todoApp.userService.enums.Role;
import lombok.Data;

@Data
public class RegisterReq {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private Role role;
}
