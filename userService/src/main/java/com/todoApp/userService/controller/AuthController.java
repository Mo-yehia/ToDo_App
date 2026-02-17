package com.todoApp.userService.controller;

import com.todoApp.userService.DTO.request.LoginReq;
import com.todoApp.userService.DTO.request.RegisterReq;
import com.todoApp.userService.DTO.response.LoginRes;
import com.todoApp.userService.DTO.response.RegisterRes;
import com.todoApp.userService.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Authentication", description = "User authentication APIs")
@RestController
@RequestMapping("/rest/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "User registration", description = "Register a new user in the system")
    @PostMapping("/register")
    public ResponseEntity<RegisterRes> register(
             @RequestBody @Valid @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Registration request body",
                    required = true)
            RegisterReq registerReq) {
        return ResponseEntity.ok(authService.register(registerReq));
    }

    @Operation(summary = "User login", description = "Authenticate a user and return a JWT token")
    @PostMapping("/login")
    public ResponseEntity<LoginRes> login(
            @RequestBody @Valid @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Login request body",
                    required = true)
            LoginReq loginReq) {
        return ResponseEntity.ok(authService.login(loginReq));
    }
}