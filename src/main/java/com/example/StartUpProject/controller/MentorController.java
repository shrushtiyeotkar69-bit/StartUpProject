package com.example.StartUpProject.controller;



import com.example.StartUpProject.model.Mentor;
import com.example.StartUpProject.repository.MentorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/startup")
public class MentorController {
    @Autowired
    private MentorRepository mentorRepository;

    public void setMentorRepository(MentorRepository mentorRepository) {
        this.mentorRepository = mentorRepository;
    }

    @GetMapping("/registerMentor")
    public String showMentorForm(Model model) {
        model.addAttribute("mentor", new Mentor());
        return "mentor_register"; // Thymeleaf view
    }

    @PostMapping("/registerMentor")
    public String saveMentor(@ModelAttribute Mentor mentor, Model model) {
        mentorRepository.save(mentor);
        model.addAttribute("message", "Mentor registered successfully!");
        return "mentor_register";
    }

    @GetMapping("/viewMentors")
    public String viewAllMentors(Model model) {
        model.addAttribute("mentors", mentorRepository.findAll());
        return "mentor_list";
    }

}