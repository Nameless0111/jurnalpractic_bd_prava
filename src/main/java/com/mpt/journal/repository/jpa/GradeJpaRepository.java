package com.mpt.journal.repository.jpa;

import com.mpt.journal.entity.jpa.GradeJpa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GradeJpaRepository extends JpaRepository<GradeJpa, Long> {
    Page<GradeJpa> findAll(Pageable pageable);
    Page<GradeJpa> findByGrade(Integer grade, Pageable pageable);
}


