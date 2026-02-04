package com.todoApp.userService.controller;

import com.todoApp.userService.DTO.request.LoginReq;
import com.todoApp.userService.DTO.request.RegisterReq;
import com.todoApp.userService.DTO.response.LoginRes;
import com.todoApp.userService.DTO.response.RegisterRes;
import com.todoApp.userService.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/rest/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<LoginRes> login(
            @RequestBody LoginReq loginReq) {
        return ResponseEntity.ok(authService.login(loginReq));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterRes> register(
            @RequestBody RegisterReq registerReq) {
        return ResponseEntity.ok(authService.register(registerReq));
    }
}