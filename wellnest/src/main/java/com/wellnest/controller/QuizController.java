package com.wellnest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QuizController {

    @GetMapping("/quiz")
    public String quizPage(Model model) {
        model.addAttribute("question", "How many glasses of water should you drink daily?");
        model.addAttribute("options", new String[]{"2-3", "5-6", "8+", "12+"});
        return "quiz";
    }
}
