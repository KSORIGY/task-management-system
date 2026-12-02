package com.ksorigy.taskmanagementsystem.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserLoginRequestDto {
    @NotBlank
    private String username;
    @NotBlank
    @Size(min = 8, max = 20)
    private String password;
}
