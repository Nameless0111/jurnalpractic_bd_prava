package com.mpt.journal.repository.jpa;

import com.mpt.journal.entity.jpa.StudentJpa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentJpaRepository extends JpaRepository<StudentJpa, Long> {
    Page<StudentJpa> findAll(Pageable pageable);
    Page<StudentJpa> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<StudentJpa> findByLastNameContainingIgnoreCase(String lastName, Pageable pageable);
    Page<StudentJpa> findByFirstNameContainingIgnoreCase(String firstName, Pageable pageable);
}


