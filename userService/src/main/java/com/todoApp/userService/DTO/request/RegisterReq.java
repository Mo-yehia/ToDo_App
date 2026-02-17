package com.todoApp.userService.DTO.request;

import com.todoApp.userService.enums.Role;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "Register request object")
@Data
public class RegisterReq {
    @Schema(example = "Mohamed")
    @NotBlank(message = "First name is required")
    private String firstName;

    @Schema(example = "Yehia")
    @NotBlank(message = "Last name is required")
    private String lastName;

    @Schema(example = "m.yehia")
    @NotBlank(message = "Username is required")
    private String username;

    @Schema(example = "password123")
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @Schema(
            description = "User role",
            allowableValues = {"USER", "ADMIN"})
    @NotNull(message = "Role is required")
    private Role role;
}
