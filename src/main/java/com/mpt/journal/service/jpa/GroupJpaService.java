package com.mpt.journal.service.jpa;

import com.mpt.journal.entity.jpa.GroupJpa;
import com.mpt.journal.repository.jpa.GroupJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class GroupJpaService {

    private final GroupJpaRepository repository;

    public GroupJpaService(GroupJpaRepository repository) {
        this.repository = repository;
    }

    public Page<GroupJpa> page(int page, int size) {
        Pageable pageable = PageRequest.of(page, Math.max(size, 10));
        return repository.findAll(pageable);
    }

    public GroupJpa create(GroupJpa g) { return repository.save(g); }

    public Optional<GroupJpa> findById(Long id) { return repository.findById(id); }

    public GroupJpa update(GroupJpa g) { return repository.save(g); }

    public void physicalDelete(Long id) { repository.deleteById(id); }

    public void logicalDelete(Long id) { /* мягкое удаление не поддерживается в текущей схеме */ }
}


