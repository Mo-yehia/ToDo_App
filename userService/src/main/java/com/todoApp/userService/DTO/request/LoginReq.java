package com.todoApp.userService.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Schema(description = "Login request object")
@Data
public class LoginReq {
    @Schema(example = "m.yehia")
    @NotBlank(message = "Username is required")
    private String username;

    @Schema(example = "password123")
    @NotBlank(message = "Password is required")
    private String password;
}
