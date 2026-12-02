package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.user.UserLoginRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserLoginResponseDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRegistrationRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserResponseDto;
import com.ksorigy.taskmanagementsystem.exception.RegistrationException;
import com.ksorigy.taskmanagementsystem.security.AuthenticationService;
import com.ksorigy.taskmanagementsystem.service.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Authentication", description = "Endpoints for user authentication")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthenticationController {
    private final UserService userService;
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a new user", description = "Creates a new user account")
    public UserResponseDto register(@RequestBody @Valid UserRegistrationRequestDto requestDto)
            throws RegistrationException {
        return userService.register(requestDto);
    }

    @PostMapping("/login")
    @Operation(summary = "Login a user", description = "Authenticate user and return JWT-token")
    public UserLoginResponseDto login(@RequestBody @Valid UserLoginRequestDto requestDto) {
        return authenticationService.authenticate(requestDto);
    }

}
