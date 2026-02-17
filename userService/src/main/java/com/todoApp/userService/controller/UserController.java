package com.todoApp.userService.controller;


import com.todoApp.userService.entity.UserEntity;
import com.todoApp.userService.service.AuthService;
import com.todoApp.userService.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Users", description = "User management APIs")
@RestController
@RequestMapping("/rest/users")
@RequiredArgsConstructor
public class UserController {
    private final AuthService authService;
    private final UserService userService;


    @Operation(
            summary = "Delete authenticated user",
            description = "Deletes the currently authenticated user. Requires JWT authentication.",
            security = @SecurityRequirement(name = "bearerAuth")
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized, invalid or missing JWT")
    })
    @DeleteMapping()
    public ResponseEntity<String> deleteUser(
            @RequestHeader("Authorization") @Parameter(description = "JWT token in the format: Bearer {token}", required = true)
            String authHeader
    ) {
        UserEntity user = authService.getAuthenticatedUser(authHeader);

        boolean deleted = userService.deleteUserById(user.getId());
        if (deleted) {
            return ResponseEntity.ok("User deleted successfully.");
        } else {
            return ResponseEntity.status(404).body("User not found.");
        }
    }

}
