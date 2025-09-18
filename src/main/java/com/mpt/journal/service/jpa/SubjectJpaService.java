package com.mpt.journal.service.jpa;

import com.mpt.journal.entity.jpa.SubjectJpa;
import com.mpt.journal.repository.jpa.SubjectJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class SubjectJpaService {

    private final SubjectJpaRepository repository;

    public SubjectJpaService(SubjectJpaRepository repository) {
        this.repository = repository;
    }

    public Page<SubjectJpa> page(int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.max(size, 10));
        return repository.findAll(pageable);
    }

    public Page<SubjectJpa> searchByName(String q, int page, int size) {
        return repository.findByNameContainingIgnoreCase(q, PageRequest.of(page, Math.max(size, 10)));
    }

    public SubjectJpa create(SubjectJpa s) { return repository.save(s); }

    public Optional<SubjectJpa> findById(Long id) { return repository.findById(id); }

    public SubjectJpa update(SubjectJpa s) { return repository.save(s); }

    public void physicalDelete(Long id) { repository.deleteById(id); }

    public void logicalDelete(Long id) { /* мягкое удаление не поддерживается в текущей схеме */ }
}


