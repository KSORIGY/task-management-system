package com.ksorigy.taskmanagementsystem.mapper;

import com.ksorigy.taskmanagementsystem.dto.user.UserRegistrationRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserResponseDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toModel(UserRegistrationRequestDto userRegistrationRequestDto);

    UserResponseDto toDto(User user);

    @BeanMapping(nullValuePropertyMappingStrategy
            = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(
            UserUpdateRequestDto userUpdateRequestDto,
            @MappingTarget User user
    );

}
