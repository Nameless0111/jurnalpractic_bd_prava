package com.mpt.journal.repository.jpa;

import com.mpt.journal.entity.jpa.SubjectJpa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectJpaRepository extends JpaRepository<SubjectJpa, Long> {
    Page<SubjectJpa> findAll(Pageable pageable);
    Page<SubjectJpa> findByNameContainingIgnoreCase(String name, Pageable pageable);
}


