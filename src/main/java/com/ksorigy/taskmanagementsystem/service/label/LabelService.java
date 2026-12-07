package com.ksorigy.taskmanagementsystem.service.label;

import com.ksorigy.taskmanagementsystem.dto.label.LabelRequestDto;
import com.ksorigy.taskmanagementsystem.dto.label.LabelResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface LabelService {
    LabelResponseDto createLabel(LabelRequestDto requestDto);

    Page<LabelResponseDto> getAllLabels(Pageable pageable);

    LabelResponseDto getLabelById(Long id);

    LabelResponseDto updateLabel(Long id, LabelRequestDto requestDto);

    void deleteLabel(Long id);
}
