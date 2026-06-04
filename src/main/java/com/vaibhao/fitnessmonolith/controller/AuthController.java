package com.vaibhao.fitnessmonolith.controller;

import com.vaibhao.fitnessmonolith.DTO.Request.LoginRequestDTO;
import com.vaibhao.fitnessmonolith.DTO.Request.UserRequestDTO;
import com.vaibhao.fitnessmonolith.DTO.Response.ApiResponse;
import com.vaibhao.fitnessmonolith.DTO.Response.LoginResponseDTO;
import com.vaibhao.fitnessmonolith.DTO.Response.UserResponseDTO;
import com.vaibhao.fitnessmonolith.model.UserModel;
import com.vaibhao.fitnessmonolith.security.JwtUtils;
import com.vaibhao.fitnessmonolith.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    private final JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponseDTO>> register(@Valid @RequestBody UserRequestDTO userRequestDTO) {
        UserResponseDTO response = userService.register(userRequestDTO);
        return ResponseEntity.ok(ApiResponse.success(response, "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponseDTO>> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        UserModel userModel = userService.authenticate(loginRequestDTO);
        String token = jwtUtils.generateToken(userModel.getId(), userModel.getRole().name());
        LoginResponseDTO response = new LoginResponseDTO(token, userService.mapToResponseDTO(userModel));
        return ResponseEntity.ok(ApiResponse.success(response, "Login successful"));
    }
}
