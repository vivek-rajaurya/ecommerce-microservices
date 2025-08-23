package com.user_service.repository;

import com.user_service.entity.Role;
import com.user_service.entity.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface RoleRepository extends JpaRepository<Role, Long> {
    boolean existsByName(RoleType role);
    Optional<Role> findByName(RoleType role);
}
