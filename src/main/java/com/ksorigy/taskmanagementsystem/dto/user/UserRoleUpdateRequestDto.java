package com.ksorigy.taskmanagementsystem.dto.user;

import com.ksorigy.taskmanagementsystem.model.RoleName;
import jakarta.validation.constraints.NotEmpty;
import java.util.Set;
import lombok.Data;

@Data
public class UserRoleUpdateRequestDto {
    @NotEmpty
    private Set<RoleName> roles;
}
