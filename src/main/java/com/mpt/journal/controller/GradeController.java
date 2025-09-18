package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.GradeJpa;
import com.mpt.journal.entity.jpa.StudentJpa;
import com.mpt.journal.entity.jpa.SubjectJpa;
import com.mpt.journal.service.jpa.GradeJpaService;
import com.mpt.journal.service.jpa.StudentJpaService;
import com.mpt.journal.service.jpa.SubjectJpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class GradeController {

    @Autowired
    private GradeJpaService gradeService;
    @Autowired
    private StudentJpaService studentService;
    @Autowired
    private SubjectJpaService subjectService;

    @GetMapping("/grades")
    public String list(Model model,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       @RequestParam(required = false) Integer grade) {

        Page<GradeJpa> pageData = (grade != null)
                ? gradeService.searchByExactGrade(grade, page, size)
                : gradeService.page(page, size);

        model.addAttribute("grades", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());
        model.addAttribute("searchGrade", grade);

        List<StudentJpa> students = studentService.page(0, 1000, "id", "asc").getContent();
        List<SubjectJpa> subjects = subjectService.page(0, 1000).getContent();
        model.addAttribute("students", students);
        model.addAttribute("subjects", subjects);

        return "gradeList";
    }

    @PostMapping("/grades/add")
    public String add(@RequestParam Long studentId,
                      @RequestParam Long subjectId,
                      @RequestParam Integer grade) {
        GradeJpa g = new GradeJpa();
        studentService.findById(studentId).ifPresent(g::setStudent);
        subjectService.findById(subjectId).ifPresent(g::setSubject);
        g.setGrade(grade);
        gradeService.create(g);
        return "redirect:/grades";
    }

    @PostMapping("/grades/update")
    public String update(@RequestParam Long id,
                         @RequestParam Long studentId,
                         @RequestParam Long subjectId,
                         @RequestParam Integer grade) {
        gradeService.findById(id).ifPresent(g -> {
            studentService.findById(studentId).ifPresent(g::setStudent);
            subjectService.findById(subjectId).ifPresent(g::setSubject);
            g.setGrade(grade);
            gradeService.update(g);
        });
        return "redirect:/grades";
    }

    @PostMapping("/grades/delete")
    public String delete(@RequestParam Long id) {
        gradeService.physicalDelete(id);
        return "redirect:/grades";
    }

    @PostMapping("/grades/logical-delete")
    public String logicalDelete(@RequestParam Long id) {
        gradeService.logicalDelete(id);
        return "redirect:/grades";
    }

    @PostMapping("/grades/bulk-delete")
    public String bulkLogical(@RequestParam String ids) {
        List<Long> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .collect(Collectors.toList());
        idList.forEach(gradeService::logicalDelete);
        return "redirect:/grades";
    }
}
