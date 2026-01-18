package com.example.StartUpProject.controller;


import com.example.StartUpProject.model.AIAnalysisService;
import com.example.StartUpProject.repository.MentorRepository;
import com.example.StartUpProject.repository.StartupRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/startup")
public class StartupController {
    @Autowired
    private StartupRepository startupRepository;


    public void setStartupRepository(StartupRepository startupRepository) {
        this.startupRepository = startupRepository;
    }


    @Autowired
    private AIAnalysisService aiService;

    @GetMapping("/home")
    public String showhome() {
        return "home";
    }

    @GetMapping("/about")
    public String showaboutus() {
        return "about";
    }

    @GetMapping("/contact")
    public String showcontactus() {
        return "contact";
    }


    @Autowired
    private MentorRepository mentorRepository;


    @GetMapping("/viewStartUp")
    public String viewAllStartUp(Model model) {
        model.addAttribute("startup", startupRepository.findAll());
        return "startup_list";
    }
    @GetMapping("/delete/{mobile}")
    public String deleteStartUpUser(@PathVariable String mobile, HttpSession session) {
        if(session.getAttribute("startup")==null){
            return "redirect:/startup/viewStartUp";
        }
        startupRepository.deleteByMobile(mobile);
        return "redirect:/startup/dashboard";
    }
}