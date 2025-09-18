package com.example.project2.model;

import jakarta.persistence.*;

import java.util.Collection;

@Entity
@Table(name = "marks")
public class Marks {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    @OneToMany(mappedBy = "marks", fetch = FetchType.EAGER)
    private Collection<StudentModel> studentModels;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Collection<StudentModel> getStudentModels() {
        return studentModels;
    }

    public void setStudentModels(Collection<StudentModel> studentModels) {
        this.studentModels = studentModels;
    }
}
