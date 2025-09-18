package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.ProfileJpa;
import com.mpt.journal.entity.jpa.StudentJpa;
import com.mpt.journal.service.jpa.ProfileJpaService;
import com.mpt.journal.service.jpa.StudentJpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/profiles")
public class ProfileController {

    @Autowired
    private ProfileJpaService profileService;

    @Autowired
    private StudentJpaService studentService;

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Page<ProfileJpa> pageData = profileService.page(page, size);
        model.addAttribute("profiles", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());

        List<StudentJpa> students = studentService.page(0, 1000, "id", "asc").getContent();
        model.addAttribute("students", students);
        return "profileList";
    }

    @PostMapping("/add")
    public String add(@RequestParam Long studentId,
                      @RequestParam String email,
                      @RequestParam(required = false) String phone,
                      @RequestParam(required = false) String birthDate) {
        ProfileJpa p = new ProfileJpa();
        studentService.findById(studentId).ifPresent(p::setStudent);
        p.setEmail(email);
        p.setPhone(phone);
        if (birthDate != null && !birthDate.isBlank()) {
            p.setBirthDate(LocalDate.parse(birthDate));
        }
        profileService.create(p);
        return "redirect:/profiles";
    }

    @PostMapping("/update")
    public String update(@RequestParam Long id,
                         @RequestParam Long studentId,
                         @RequestParam String email,
                         @RequestParam(required = false) String phone,
                         @RequestParam(required = false) String birthDate) {
        profileService.findById(id).ifPresent(p -> {
            studentService.findById(studentId).ifPresent(p::setStudent);
            p.setEmail(email);
            p.setPhone(phone);
            if (birthDate != null && !birthDate.isBlank()) {
                p.setBirthDate(LocalDate.parse(birthDate));
            } else {
                p.setBirthDate(null);
            }
            profileService.update(p);
        });
        return "redirect:/profiles";
    }

    @PostMapping("/delete")
    public String delete(@RequestParam Long id) {
        profileService.physicalDelete(id);
        return "redirect:/profiles";
    }

    @PostMapping("/logical-delete")
    public String logicalDelete(@RequestParam Long id) {
        profileService.logicalDelete(id);
        return "redirect:/profiles";
    }
}


