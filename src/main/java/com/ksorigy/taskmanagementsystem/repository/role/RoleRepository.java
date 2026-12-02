package com.ksorigy.taskmanagementsystem.repository.role;

import com.ksorigy.taskmanagementsystem.model.Role;
import com.ksorigy.taskmanagementsystem.model.RoleName;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
