package com.ksorigy.taskmanagementsystem.dto.user;

import com.ksorigy.taskmanagementsystem.validation.FieldMatch;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@FieldMatch(fields = {"password", "repeatPassword"}, message = "Passwords don`t match")
public class UserRegistrationRequestDto {
    @NotBlank
    @Size(min = 3)
    private String username;
    @NotBlank
    @Size(min = 8, max = 20)
    private String password;
    @NotBlank
    @Size(min = 8, max = 20)
    private String repeatPassword;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    private String firstName;
    @NotBlank
    private String lastName;

}
