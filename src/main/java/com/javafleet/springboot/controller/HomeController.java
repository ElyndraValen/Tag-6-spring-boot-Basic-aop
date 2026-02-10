package com.javafleet.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Home Controller
 * 
 * Zeigt die Startseite mit Projekt-Informationen
 */
@Controller
public class HomeController {
    
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("title", "Spring Boot Basic - Tag 6");
        return "index";
    }
}
