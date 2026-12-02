package com.ksorigy.taskmanagementsystem.dto.user;

import com.ksorigy.taskmanagementsystem.validation.FieldMatch;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@FieldMatch(fields = {"newPassword", "repeatNewPassword"}, message = "New passwords don't match")
public class UserPasswordUpdateRequestDto {
    @NotBlank
    private String currentPassword;
    @NotBlank
    @Size(min = 8, max = 20)
    private String newPassword;
    @NotBlank
    @Size(min = 8, max = 20)
    private String repeatNewPassword;
}
