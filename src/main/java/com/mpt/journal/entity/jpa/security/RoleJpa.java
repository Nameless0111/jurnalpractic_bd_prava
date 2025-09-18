package com.mpt.journal.entity.jpa.security;

import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class RoleJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Long id;

    @Column(name = "name", nullable = false, unique = true, length = 50)
    private String name; // e.g. ROLE_ADMIN, ROLE_USER, ROLE_MANAGER

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}


