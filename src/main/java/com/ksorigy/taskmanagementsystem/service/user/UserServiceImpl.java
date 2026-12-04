package com.ksorigy.taskmanagementsystem.service.user;

import com.ksorigy.taskmanagementsystem.dto.user.UserPasswordUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRegistrationRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserResponseDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserRoleUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.dto.user.UserUpdateRequestDto;
import com.ksorigy.taskmanagementsystem.exception.EntityAlreadyExistsException;
import com.ksorigy.taskmanagementsystem.exception.EntityNotFoundException;
import com.ksorigy.taskmanagementsystem.exception.RegistrationException;
import com.ksorigy.taskmanagementsystem.mapper.UserMapper;
import com.ksorigy.taskmanagementsystem.model.Role;
import com.ksorigy.taskmanagementsystem.model.RoleName;
import com.ksorigy.taskmanagementsystem.model.User;
import com.ksorigy.taskmanagementsystem.repository.role.RoleRepository;
import com.ksorigy.taskmanagementsystem.repository.user.UserRepository;
import java.util.Set;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto register(UserRegistrationRequestDto requestDto)
            throws RegistrationException {
        if (userRepository.existsByUsername(requestDto.getUsername())
                || userRepository.existsByEmail(requestDto.getEmail())) {
            throw new RegistrationException("Can`t register user, already exists: "
            + requestDto.getUsername() + ", "
                    + requestDto.getEmail());
        }

        User user = userMapper.toModel(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));

        Role role = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(
                        () -> new EntityNotFoundException("Can`t find role: "
                        + RoleName.ROLE_USER.name())
                );
        user.setRoles(Set.of(role));

        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public UserResponseDto getCurrentUserProfile(Long userId) {
        User user = findUserById(userId);

        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDto updateProfile(Long userId, UserUpdateRequestDto requestDto) {
        User user = findUserById(userId);

        if (requestDto.getUsername() != null
                && !requestDto.getUsername().equals(user.getUsername())
                && userRepository.existsByUsername(requestDto.getUsername())) {
            throw new EntityAlreadyExistsException("Username is already taken: "
                    + requestDto.getUsername());
        }

        if (requestDto.getEmail() != null
                && !requestDto.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(requestDto.getEmail())) {
            throw new EntityAlreadyExistsException("Email is already exists: "
                    + requestDto.getEmail());
        }

        userMapper.updateUserFromDto(requestDto, user);

        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public void updatePassword(Long userId, UserPasswordUpdateRequestDto requestDto) {
        User user = findUserById(userId);

        if (!passwordEncoder.matches(requestDto.getCurrentPassword(), user.getPassword())) {
            throw new BadCredentialsException("Current password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(requestDto.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    public UserResponseDto updateUserRoles(Long userId,
                                           UserRoleUpdateRequestDto requestDto,
                                           Long currentUserId) {
        if (currentUserId.equals(userId)) {
            throw new AccessDeniedException("Admin can`t change his own role");
        }

        User user = findUserById(userId);

        Set<Role> roles = requestDto.getRoles().stream()
                .map(roleName -> roleRepository.findByName(roleName)
                        .orElseThrow(
                                () -> new EntityNotFoundException(
                                        "Can`t find Role: " + roleName))
                )
                .collect(Collectors.toSet());

        user.setRoles(roles);

        return userMapper.toDto(userRepository.save(user));
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Can't find user by id: " + userId));
    }
}
