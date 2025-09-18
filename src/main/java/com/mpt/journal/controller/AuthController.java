package com.mpt.journal.controller;

import com.mpt.journal.entity.jpa.security.RoleJpa;
import com.mpt.journal.entity.jpa.security.UserJpa;
import com.mpt.journal.repository.jpa.security.RoleRepository;
import com.mpt.journal.repository.jpa.security.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Set;

@Controller
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerPage() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam(defaultValue = "USER") String role,
                           Model model) {
        if (username == null || username.isBlank() || password == null || password.length() < 8) {
            model.addAttribute("error", "Некорректные данные. Пароль минимум 8 символов.");
            return "register";
        }
        if (userRepository.existsByUsername(username)) {
            model.addAttribute("error", "Имя пользователя занято");
            return "register";
        }
        UserJpa u = new UserJpa();
        u.setUsername(username);
        u.setPasswordHash(passwordEncoder.encode(password));
        RoleJpa r = roleRepository.findByName("ROLE_" + role.toUpperCase())
                .orElseGet(() -> {
                    RoleJpa nr = new RoleJpa();
                    nr.setName("ROLE_" + role.toUpperCase());
                    return roleRepository.save(nr);
                });
        u.setRoles(Set.of(r));
        userRepository.save(u);
        return "redirect:/login";
    }
}


