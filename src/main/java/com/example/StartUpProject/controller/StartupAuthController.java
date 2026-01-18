package com.example.StartUpProject.controller;




import com.example.StartUpProject.model.AIAnalysisService;
import com.example.StartUpProject.model.Startup;
import com.example.StartUpProject.repository.StartupRepository;
import com.example.StartUpProject.service.StartupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/startup")
public class StartupAuthController {

    private final StartupService startupService;
    private final StartupRepository startupRepo;


    @Autowired
    private AIAnalysisService aiService;

    public StartupAuthController(StartupService startupService, StartupRepository startupRepo) {
        this.startupService = startupService;
        this.startupRepo = startupRepo;
    }


    // Registration form
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("startup", new Startup());
        return "register_startup"; // Thymeleaf template
    }

    // Handle registration
    @PostMapping("/register")
    public String registerStartup(@ModelAttribute Startup startup,
                                  @RequestParam("password") String password,
                                  Model model, HttpSession session) {
        // check existing email
        if (startupRepo.findByEmail(startup.getEmail()) != null) {
            model.addAttribute("error", "Email already registered. Please login or use another email.");
            return "register_startup";
        }

        Startup saved = startupService.registerStartup(startup, password);
        aiService.analyzeStartupIdea(startup); // AI feedback generation
        startupRepo.save(startup);
        // set session attributes
        session.setAttribute("startupId", saved.getId());
        session.setAttribute("startupName", saved.getStartupName());
        model.addAttribute("aiFeedback", startup.getAiEvaluation());
        model.addAttribute("aiScore", startup.getAiScore());
        return "redirect:/startup/dashboard";
    }

    // Login form
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("Start", "");
        return "startup_login";
    }

    // Handle login
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        Model model, HttpSession session) {
        Startup s = startupService.login(email, password);
        if (s == null) {
            model.addAttribute("error", "Invalid email or password");
            return "startup_login";
        }
        session.setAttribute("startupId", s.getId());
        session.setAttribute("startupName", s.getStartupName());
        return "redirect:/startup/dashboard";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(Model model, HttpSession session) {
        Object idObj = session.getAttribute("startupId");
        if (idObj == null) return "redirect:/startup/login";
        Long id = (Long) idObj;
        Startup s = startupRepo.findById(id).orElse(null);
        if (s == null) return "redirect:/startup/login";

        model.addAttribute("startup", s);
        return "startup_dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}