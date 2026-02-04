package com.todoApp.userService.service;

import com.todoApp.userService.entity.TokenEntity;
import com.todoApp.userService.entity.UserEntity;
import com.todoApp.userService.enums.TokenType;
import com.todoApp.userService.DTO.request.LoginReq;
import com.todoApp.userService.DTO.request.RegisterReq;
import com.todoApp.userService.DTO.response.LoginRes;
import com.todoApp.userService.DTO.response.RegisterRes;
import com.todoApp.userService.repository.TokenRepo;
import com.todoApp.userService.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final TokenRepo tokenRepo;
    private final JwtService jwtService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;


    private void saveUserToken(UserEntity user, String jwtToken) {
        TokenEntity token = TokenEntity.builder()
                .user(user)
                .token(jwtToken)
                .tokenType(TokenType.BEARER)
                .expired(false)
                .revoked(false)
                .build();
        tokenRepo.save(token);
    }

    public RegisterRes register(RegisterReq request) {
        UserEntity user = UserEntity.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        UserEntity savedUser = userRepo.save(user);
        Map<String , Object> extraClaims = new HashMap<>();
        String jwtToken = jwtService.createToken(user , extraClaims);
        saveUserToken(savedUser, jwtToken);
        return new RegisterRes(jwtToken);
    }

    public LoginRes login(LoginReq loginReq) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginReq.getUsername(), loginReq.getPassword())
        );

        UserEntity existUser = userRepo.findUserByUsername(loginReq.getUsername()).orElseThrow();
        Map<String , Object> extraClaims = new HashMap<>();
        String jwtToken = jwtService.createToken(existUser , extraClaims);
        saveUserToken(existUser, jwtToken);
        return new LoginRes(jwtToken);
    }

    public UserEntity getAuthenticatedUser(String authHeader) {
        String token = authHeader.substring(7);
        String username = jwtService.extractUsername(token);

        return userRepo.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    public boolean deleteUserById(Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
