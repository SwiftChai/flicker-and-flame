package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;


@Controller
public class AboutController {

    @GetMapping("/about")
    public String showAboutPage(Model model ) {
        model.addAttribute("title", "About Flicker and FLame");
        return "about";
    }
}
