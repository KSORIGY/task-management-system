package com.ksorigy.taskmanagementsystem.mapper;

import com.ksorigy.taskmanagementsystem.dto.project.CreateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.dto.project.ProjectResponseDto;
import com.ksorigy.taskmanagementsystem.dto.project.UpdateProjectRequestDto;
import com.ksorigy.taskmanagementsystem.model.Project;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProjectMapper {
    @Mapping(target = "ownerId", source = "owner.id")
    ProjectResponseDto toDto(Project project);

    Project toModel(CreateProjectRequestDto requestDto);

    void updateProject(UpdateProjectRequestDto updateProjectRequestDto,
                       @MappingTarget Project project);
}
