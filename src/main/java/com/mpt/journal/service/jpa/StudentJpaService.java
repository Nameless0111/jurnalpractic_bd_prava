package com.mpt.journal.service.jpa;

import com.mpt.journal.entity.jpa.StudentJpa;
import com.mpt.journal.repository.jpa.StudentJpaRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Primary
@Transactional
public class StudentJpaService {

    private final StudentJpaRepository repository;

    public StudentJpaService(StudentJpaRepository repository) {
        this.repository = repository;
    }

    public Page<StudentJpa> page(int page, int size, String sortBy, String dir) {
        Sort sort = (dir != null && dir.equalsIgnoreCase("desc")) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, Math.max(size, 10), sort);
        return repository.findAll(pageable);
    }

    public Page<StudentJpa> searchByName(String q, int page, int size) {
        return repository.findByNameContainingIgnoreCase(q, PageRequest.of(page, Math.max(size, 10)));
    }

    public Page<StudentJpa> searchByLastName(String q, int page, int size) {
        return repository.findByLastNameContainingIgnoreCase(q, PageRequest.of(page, Math.max(size, 10)));
    }

    public Page<StudentJpa> searchByFirstName(String q, int page, int size) {
        return repository.findByFirstNameContainingIgnoreCase(q, PageRequest.of(page, Math.max(size, 10)));
    }

    public StudentJpa create(StudentJpa s) { return repository.save(s); }

    public Optional<StudentJpa> findById(Long id) { return repository.findById(id); }

    public StudentJpa update(StudentJpa s) { return repository.save(s); }

    public void physicalDelete(Long id) { repository.deleteById(id); }

    public void logicalDelete(Long id) { /* без поля deleted в этой схеме можно реализовать мягкое удаление позже */ }
}


