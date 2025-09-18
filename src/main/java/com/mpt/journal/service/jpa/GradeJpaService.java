package com.mpt.journal.service.jpa;

import com.mpt.journal.entity.jpa.GradeJpa;
import com.mpt.journal.repository.jpa.GradeJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class GradeJpaService {

    private final GradeJpaRepository repository;

    public GradeJpaService(GradeJpaRepository repository) {
        this.repository = repository;
    }

    public Page<GradeJpa> page(int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.max(size, 10));
        return repository.findAll(pageable);
    }

    public Page<GradeJpa> searchByExactGrade(Integer grade, int page, int size) {
        return repository.findByGrade(grade, PageRequest.of(page, Math.max(size, 10)));
    }

    public GradeJpa create(GradeJpa g) { return repository.save(g); }

    public Optional<GradeJpa> findById(Long id) { return repository.findById(id); }

    public GradeJpa update(GradeJpa g) { return repository.save(g); }

    public void physicalDelete(Long id) { repository.deleteById(id); }

    public void logicalDelete(Long id) { /* мягкое удаление не поддерживается в текущей схеме */ }
}


