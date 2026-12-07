package com.ksorigy.taskmanagementsystem.mapper;

import com.ksorigy.taskmanagementsystem.dto.label.LabelRequestDto;
import com.ksorigy.taskmanagementsystem.dto.label.LabelResponseDto;
import com.ksorigy.taskmanagementsystem.model.Label;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface LabelMapper {
    LabelResponseDto toDto(Label label);

    Label toModel(LabelRequestDto labelRequestDto);

    void updateLabel(@MappingTarget Label label, LabelRequestDto requestDto);
}
