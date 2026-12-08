package com.ksorigy.taskmanagementsystem.dto.task;

import com.ksorigy.taskmanagementsystem.model.TaskPriority;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.Set;
import lombok.Data;

@Data
public class CreateTaskRequestDto {
    @NotBlank
    @Size(max = 255)
    private String name;
    @Size(max = 2000)
    private String description;
    @NotNull
    private TaskPriority priority;
    @NotNull
    @FutureOrPresent
    private LocalDate dueDate;
    @NotNull
    @Positive
    private Long projectId;
    @Positive
    private Long assigneeId;
    private Set<@NotNull @Positive Long> labelIds;
}
