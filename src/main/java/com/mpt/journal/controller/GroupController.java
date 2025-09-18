package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.GroupJpa;
import com.mpt.journal.service.jpa.GroupJpaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

@Controller
@RequestMapping("/groups")
@Validated
public class GroupController {

    private final GroupJpaService groupService;

    public GroupController(GroupJpaService groupService) {
        this.groupService = groupService;
    }

    @GetMapping
    public String list(@RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Page<GroupJpa> pageData = groupService.page(page, size);
        model.addAttribute("groups", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());
        return "groupList";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute GroupJpa group) {
        groupService.create(group);
        return "redirect:/groups";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute GroupJpa group) {
        groupService.update(group);
        return "redirect:/groups";
    }

    @PostMapping("/logical-delete")
    public String logicalDelete(@RequestParam Long id) {
        groupService.logicalDelete(id);
        return "redirect:/groups";
    }

    @PostMapping("/delete")
    public String physicalDelete(@RequestParam Long id) {
        groupService.physicalDelete(id);
        return "redirect:/groups";
    }
}


