package com.mpt.journal.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileHubController {

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }
}


