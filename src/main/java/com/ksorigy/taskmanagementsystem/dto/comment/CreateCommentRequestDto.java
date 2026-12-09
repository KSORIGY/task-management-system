package com.ksorigy.taskmanagementsystem.dto.comment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateCommentRequestDto {
    @NotNull
    @Positive
    private Long taskId;
    @NotBlank
    @Size(max = 1000)
    private String text;
}
