package com.smd.user.management.repository;

import com.smd.user.management.entity.RoleTbl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleTbl, Integer> {
    Optional<RoleTbl> findByRoleName(String roleName);
}
