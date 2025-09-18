package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.SubjectJpa;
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
public class SubjectController {

    @Autowired
    private SubjectJpaService subjectService;

    @GetMapping("/subjects")
    public String getAllSubjects(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search) {

        Page<SubjectJpa> pageData = (search != null && !search.isBlank())
                ? subjectService.searchByName(search, page, size)
                : subjectService.page(page, size);

        model.addAttribute("subjects", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());
        model.addAttribute("search", search);
        return "subjectList";
    }

    @PostMapping("/subjects/add")
    public String addSubject(@RequestParam String name,
                            @RequestParam(required = false) String description) {
        SubjectJpa s = new SubjectJpa();
        s.setName(name);
        s.setDescription(description);
        subjectService.create(s);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/update")
    public String updateSubject(@RequestParam Long id,
                               @RequestParam String name,
                               @RequestParam(required = false) String description) {
        subjectService.findById(id).ifPresent(sub -> {
            sub.setName(name);
            sub.setDescription(description);
            subjectService.update(sub);
        });
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/delete")
    public String deleteSubject(@RequestParam Long id) {
        subjectService.physicalDelete(id);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/logical-delete")
    public String logicalDeleteSubject(@RequestParam Long id) {
        subjectService.logicalDelete(id);
        return "redirect:/subjects";
    }

    @PostMapping("/subjects/bulk-delete")
    public String bulkDeleteSubjects(@RequestParam String ids) {
        List<Long> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Long::parseLong)
                .collect(Collectors.toList());
        idList.forEach(subjectService::logicalDelete);
        return "redirect:/subjects";
    }
}
