package com.mpt.journal.repository.jpa.security;

import com.mpt.journal.entity.jpa.security.UserJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserJpa, Long> {
    Optional<UserJpa> findByUsername(String username);
    boolean existsByUsername(String username);
}


