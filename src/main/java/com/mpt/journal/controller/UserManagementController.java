package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.security.UserJpa;
import com.mpt.journal.entity.jpa.security.RoleJpa;
import com.mpt.journal.repository.jpa.security.UserRepository;
import com.mpt.journal.repository.jpa.security.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/user-management")
public class UserManagementController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping
    public String listUsers(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "10") int size,
                           Model model) {
        Pageable pageable = PageRequest.of(page, Math.max(size, 10));
        Page<UserJpa> pageData = userRepository.findAll(pageable);
        
        model.addAttribute("users", pageData.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", pageData.getTotalPages());
        model.addAttribute("totalCount", pageData.getTotalElements());
        
        List<RoleJpa> roles = roleRepository.findAll();
        model.addAttribute("roles", roles);
        
        return "userManagement";
    }

    @PostMapping("/add")
    public String addUser(@RequestParam String username,
                         @RequestParam String password,
                         @RequestParam String roleName) {
        UserJpa user = new UserJpa();
        user.setUsername(username);
        user.setPasswordHash(passwordEncoder.encode(password));
        
        RoleJpa role = roleRepository.findByName(roleName).orElse(null);
        if (role != null) {
            user.setRoles(Set.of(role));
        }
        
        userRepository.save(user);
        return "redirect:/user-management";
    }

    @PostMapping("/update")
    public String updateUser(@RequestParam Long id,
                           @RequestParam String username,
                           @RequestParam(required = false) String password,
                           @RequestParam String roleName) {
        userRepository.findById(id).ifPresent(user -> {
            user.setUsername(username);
            if (password != null && !password.trim().isEmpty()) {
                user.setPasswordHash(passwordEncoder.encode(password));
            }
            
            RoleJpa role = roleRepository.findByName(roleName).orElse(null);
            if (role != null) {
                user.setRoles(Set.of(role));
            }
            
            userRepository.save(user);
        });
        return "redirect:/user-management";
    }

    @PostMapping("/delete")
    public String deleteUser(@RequestParam Long id) {
        userRepository.deleteById(id);
        return "redirect:/user-management";
    }
}
