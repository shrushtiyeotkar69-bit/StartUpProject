package com.example.StartUpProject.controller;




import com.example.StartUpProject.model.Application;
import com.example.StartUpProject.model.Startup;
import com.example.StartUpProject.repository.ApplicationRepository;
import com.example.StartUpProject.repository.StartupRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/startup")
public class ApplicationController {

    private final StartupRepository startupRepo;
    private final ApplicationRepository applicationRepo;

    public ApplicationController(StartupRepository startupRepo, ApplicationRepository applicationRepo) {
        this.startupRepo = startupRepo;
        this.applicationRepo = applicationRepo;
    }

    // Show Application Form
    @GetMapping("/apply/{startupId}")
    public String showApplicationForm(@PathVariable Long startupId, Model model, HttpSession session) {
        if (session.getAttribute("startupId") == null) return "redirect:/startup/login";

        Startup startup = startupRepo.findById(startupId).orElse(null);
        if (startup == null) return "redirect:/startup/dashboard";

        model.addAttribute("startup", startup);
        model.addAttribute("application", new Application());
        return "apply_form";
    }

    // Submit Application
    @PostMapping("/apply/{startupId}")
    public String submitApplication(@PathVariable Long startupId,
                                    @ModelAttribute Application application,
                                    HttpSession session,
                                    Model model) {

        Long sessionStartupId = (Long) session.getAttribute("startupId");
        if (sessionStartupId == null || !sessionStartupId.equals(startupId))
            return "redirect:/startup/login";

        Startup startup = startupRepo.findById(startupId).orElse(null);
        application.setStartup(startup);

        applicationRepo.save(application);

        return "redirect:/startup/myApplications";
    }

    // View My Applications
    @GetMapping("/myApplications")
    public String myApplications(Model model, HttpSession session) {
        Long startupId = (Long) session.getAttribute("startupId");
        if (startupId == null) return "redirect:/startup/login";

        Startup startup = startupRepo.findById(startupId).orElse(null);

        model.addAttribute("applications", applicationRepo.findByStartup(startup));
        return "my_applications";
    }
}