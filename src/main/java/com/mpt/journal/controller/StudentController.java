package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.GroupJpa;
import com.mpt.journal.entity.jpa.StudentJpa;
import com.mpt.journal.service.jpa.GroupJpaService;
import com.mpt.journal.service.jpa.StudentJpaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


//Основная бизнес-логика нашего проекта
@Controller
public class StudentController {

    @Autowired
    private StudentJpaService studentService;

    @Autowired
    private GroupJpaService groupService;

    @GetMapping("/students")
    public String getAllStudents(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String search,
                                @RequestParam(required = false) String searchType,
                                @RequestParam(defaultValue = "id") String sortBy,
                                @RequestParam(defaultValue = "asc") String dir) {

        Page<StudentJpa> pageData;
        if (search != null && !search.trim().isEmpty() && searchType != null) {
            switch (searchType) {
                case "name":
                    pageData = studentService.searchByName(search, page, size);
                    break;
                case "lastName":
                    pageData = studentService.searchByLastName(search, page, size);
                    break;
                case "firstName":
                    pageData = studentService.searchByFirstName(search, page, size);
                    break;
                default:
                    pageData = studentService.page(page, size, sortBy, dir);
            }
        } else {
            pageData = studentService.page(page, size, sortBy, dir);
        }

        model.addAttribute("students", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());
        model.addAttribute("search", search);
        model.addAttribute("searchType", searchType);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("dir", dir);

        List<GroupJpa> groups = groupService.page(0, 1000).getContent();
        model.addAttribute("groups", groups);

        return "studentList";
    }

    @PostMapping("/students/add")
    public String addStudent(@RequestParam String name,
                             @RequestParam String lastName,
                             @RequestParam String firstName,
                             @RequestParam(required = false) Long groupId) {
        StudentJpa s = new StudentJpa();
        s.setName(name);
        s.setLastName(lastName);
        s.setFirstName(firstName);
        if (groupId != null) {
            groupService.findById(groupId).ifPresent(s::setGroup);
        }
        studentService.create(s);
        return "redirect:/students";
    }

    @PostMapping("/students/update")
    public String updateStudent(@RequestParam Long id,
                                @RequestParam String name,
                                @RequestParam String lastName,
                                @RequestParam String firstName,
                                @RequestParam(required = false) Long groupId) {
        studentService.findById(id).ifPresent(s -> {
            s.setName(name);
            s.setLastName(lastName);
            s.setFirstName(firstName);
            if (groupId != null) {
                groupService.findById(groupId).ifPresent(s::setGroup);
            } else {
                s.setGroup(null);
            }
            studentService.update(s);
        });
        return "redirect:/students";
    }

    @PostMapping("/students/delete")
    public String deleteStudent(@RequestParam Long id) {
        studentService.physicalDelete(id);
        return "redirect:/students";
    }

    @PostMapping("/students/logical-delete")
    public String logicalDeleteStudent(@RequestParam Long id) {
        studentService.logicalDelete(id);
        return "redirect:/students";
    }

    @PostMapping("/students/bulk-delete")
    public String bulkDeleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        idList.forEach(i -> studentService.logicalDelete(Long.valueOf(i)));
        return "redirect:/students";
    }

    @PostMapping("/students/bulk-physical-delete")
    public String bulkPhysicalDeleteStudents(@RequestParam String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .collect(Collectors.toList());
        for (Integer id : idList) {
            studentService.physicalDelete(Long.valueOf(id));
        }
        return "redirect:/students";
    }
}
