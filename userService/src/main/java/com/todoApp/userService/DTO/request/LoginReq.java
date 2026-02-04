package com.todoApp.userService.DTO.request;

import lombok.Data;

@Data
public class LoginReq {
    private String username;
    private String password;
}
