package com.ksorigy.taskmanagementsystem.service.user;

import com.ksorigy.taskmanagementsystem.dto.user.UserPasswordUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRegistrationRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserResponseDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRoleUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.exception.RegistrationException;

public interface UserService {
    UserResponseDto register(UserRegistrationRequestDto requestDto)
            throws RegistrationException;

    UserResponseDto getCurrentUserProfile(Long userId);

    UserResponseDto updateProfile(Long userId, UserUpdateRequestDto requestDto);

    void updatePassword(Long userId, UserPasswordUpdateRequestDto requestDto);

    UserResponseDto updateUserRoles(Long userId,
                                    UserRoleUpdateRequestDto requestDto,
                                    Long currentUserId);
}
