package com.mpt.journal.service.jpa;

import com.mpt.journal.entity.jpa.ProfileJpa;
import com.mpt.journal.repository.jpa.ProfileJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class ProfileJpaService {

    private final ProfileJpaRepository repository;

    public ProfileJpaService(ProfileJpaRepository repository) {
        this.repository = repository;
    }

    public Page<ProfileJpa> page(int page, int size) {
        return repository.findAll(PageRequest.of(page, Math.max(size, 10)));
    }

    public ProfileJpa create(ProfileJpa p) { return repository.save(p); }

    public Optional<ProfileJpa> findById(Long id) { return repository.findById(id); }

    public ProfileJpa update(ProfileJpa p) { return repository.save(p); }

    public void physicalDelete(Long id) { repository.deleteById(id); }

    public void logicalDelete(Long id) { /* мягкое удаление не поддерживается в текущей схеме */ }
}


