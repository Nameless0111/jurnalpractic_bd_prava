package com.mpt.journal.repository.jpa;

import com.mpt.journal.entity.jpa.GroupJpa;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupJpaRepository extends JpaRepository<GroupJpa, Long> {
    Page<GroupJpa> findAll(Pageable pageable);
}


