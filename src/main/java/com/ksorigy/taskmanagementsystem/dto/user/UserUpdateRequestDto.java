package com.ksorigy.taskmanagementsystem.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequestDto {
    @Size(min = 3)
    @Pattern(regexp = "^\\S+$", message = "Username must not contain spaces")
    private String username;
    @Email
    private String email;
    @Size(min = 3)
    @Pattern(regexp = ".*\\S.*", message = "First name must not be blank")
    private String firstName;
    @Size(min = 3)
    @Pattern(regexp = ".*\\S.*", message = "Last name must not be blank")
    private String lastName;
}
