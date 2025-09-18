package com.mpt.journal.entity.jpa;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(name = "grade")
public class GradeJpa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "grade_id")
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "student_id", nullable = false)
    private StudentJpa student;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "subject_id", nullable = false)
    private SubjectJpa subject;

    @Min(1)
    @Max(5)
    @Column(name = "grade_value", nullable = false)
    private Integer grade;

    @Column(name = "grade_date", nullable = false)
    private LocalDate gradeDate = LocalDate.now();


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public StudentJpa getStudent() { return student; }
    public void setStudent(StudentJpa student) { this.student = student; }
    public SubjectJpa getSubject() { return subject; }
    public void setSubject(SubjectJpa subject) { this.subject = subject; }
    public Integer getGrade() { return grade; }
    public void setGrade(Integer grade) { this.grade = grade; }
    public LocalDate getGradeDate() { return gradeDate; }
    public void setGradeDate(LocalDate gradeDate) { this.gradeDate = gradeDate; }
    
}


