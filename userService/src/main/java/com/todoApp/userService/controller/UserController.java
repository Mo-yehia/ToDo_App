package com.todoApp.userService.controller;


import com.todoApp.userService.entity.UserEntity;
import com.todoApp.userService.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/users")
@RequiredArgsConstructor
public class UserController {
    private final AuthService authService;


    @DeleteMapping()
    public ResponseEntity<String> deleteUser(
            @RequestHeader("Authorization") String authHeader
    ) {
        UserEntity user = authService.getAuthenticatedUser(authHeader);

        boolean deleted = authService.deleteUserById(user.getId());
        if (deleted) {
            return ResponseEntity.ok("User deleted successfully.");
        }else {
            return ResponseEntity.status(404).body("User not found.");
        }
    }
}
