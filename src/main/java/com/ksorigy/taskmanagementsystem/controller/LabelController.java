package com.ksorigy.taskmanagementsystem.controller;

import com.ksorigy.taskmanagementsystem.dto.label.LabelRequestDto;
import com.ksorigy.taskmanagementsystem.dto.label.LabelResponseDto;
import com.ksorigy.taskmanagementsystem.service.label.LabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Label management", description = "Endpoints for managing labels")
@RestController
@RequestMapping("/labels")
@RequiredArgsConstructor
public class LabelController {
    private final LabelService labelService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(
            summary = "Create a new label",
            description = "Create a new global label"
    )
    public LabelResponseDto createLabel(@RequestBody @Valid LabelRequestDto requestDto) {
        return labelService.createLabel(requestDto);
    }

    @GetMapping
    @Operation(
            summary = "Get all labels",
            description = "Get a paginated list of all available labels"
    )
    public Page<LabelResponseDto> getAllLabels(Pageable pageable) {
        return labelService.getAllLabels(pageable);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get label by ID",
            description = "Retrieve a specific label by its ID"
    )
    public LabelResponseDto getLabelById(@PathVariable Long id) {
        return labelService.getLabelById(id);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    @Operation(
            summary = "Update a label",
            description = "Update an existing label by ID (Admin only)"
    )
    public LabelResponseDto updateLabel(
            @PathVariable Long id,
            @RequestBody @Valid LabelRequestDto requestDto) {
        return labelService.updateLabel(id, requestDto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a label",
            description = "Permanently delete a label by ID (Admin only)"
    )
    public void deleteLabel(@PathVariable Long id) {
        labelService.deleteLabel(id);
    }
}
