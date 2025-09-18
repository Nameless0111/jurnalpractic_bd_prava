package com.mpt.journal.repository.jpa.security;

import com.mpt.journal.entity.jpa.security.RoleJpa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleJpa, Long> {
    Optional<RoleJpa> findByName(String name);
}


