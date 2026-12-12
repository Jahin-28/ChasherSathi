
package com.chashersathi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String showHomePage(Model model) {

        model.addAttribute(
                "disclaimer",
                "সংখ্যা ও তথ্য ডেমো, সিদ্ধান্তের আগে কৃষি কর্মকর্তার পরামর্শ নিন।"
        );

        return "index";
    }
}
