package com.ksorigy.taskmanagementsystem.dto.project;

import com.ksorigy.taskmanagementsystem.model.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import lombok.Data;

@Data
public class UpdateProjectRequestDto {
    @NotBlank
    @Size(max = 255)
    private String name;
    @Size(max = 2000)
    private String description;
    @NotNull
    private LocalDate startDate;
    private LocalDate endDate;
    @NotNull
    private ProjectStatus status;

}
