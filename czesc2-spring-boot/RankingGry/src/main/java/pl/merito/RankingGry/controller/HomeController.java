package pl.merito.RankingGry.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("appName", "RankingGier");     // dane dla widoku
        model.addAttribute("today", LocalDate.now());
        model.addAttribute("gamesCount", 3);
        return "index";      // nazwa widoku → templates/index.html
    }
}
