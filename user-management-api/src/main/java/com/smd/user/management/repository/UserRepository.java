package com.smd.user.management.repository;

import com.smd.user.management.entity.UserTbl;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserTbl, Integer> {
    Optional<UserTbl> findByEmailId(String emailId);
}
