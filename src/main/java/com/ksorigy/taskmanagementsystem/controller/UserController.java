package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.user.UserPasswordUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserResponseDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRoleUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.service.user.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Users", description = "Endpoints for managing user profiles")
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "Get current user profile",
            description = "Returns profile details of the authenticated user")
    public UserResponseDto getCurrentUserProfile(@AuthenticationPrincipal User user) {
        return userService.getCurrentUserProfile(user.getId());
    }

    @PatchMapping("/me")
    @Operation(summary = "Update current user profile",
            description = "Partially updates username, email, first or last name")
    public UserResponseDto updateProfile(
            @AuthenticationPrincipal User user,
            @RequestBody @Valid UserUpdateRequestDto requestDto
    ) {
        return userService.updateProfile(user.getId(), requestDto);
    }

    @PatchMapping("/me/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Change password",
            description = "Updates password after verifying the current one")
    public void updatePassword(
            @AuthenticationPrincipal User user,
            @RequestBody @Valid UserPasswordUpdateRequestDto requestDto
    ) {
        userService.updatePassword(user.getId(), requestDto);
    }

    @PutMapping("/{id}/role")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Update user roles",
            description = "Assigns roles to a user (Admin only)")
    public UserResponseDto updateUserRoles(
            @PathVariable Long id,
            @RequestBody @Valid UserRoleUpdateRequestDto requestDto,
            @AuthenticationPrincipal User currentUser
    ) {
        return userService.updateUserRoles(id, requestDto, currentUser.getId());
    }
}
