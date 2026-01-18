package com.example.StartUpProject.controller;


import com.example.StartUpProject.model.Admin;
import com.example.StartUpProject.repository.AdminRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {


    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private JavaMailSender mailSender;

    public void setAdminRepository(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }


    // Admin Registration
    @GetMapping("/admin")
    public String showRegisterForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "admin";
    }

    @PostMapping("/admin")
    public String registerAdmin(@ModelAttribute Admin admin, Model model) {
        if (adminRepository.findByEmail(admin.getEmail()) != null)
        {
            model.addAttribute("message", "Email already registered!");
            return "admin";
        }
        adminRepository.save(admin);
        model.addAttribute("message", "Admin registered successfully!");
        return "dashboard";
    }

    // Admin Login
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("admin", new Admin());
        return "login";
    }

    @PostMapping("/afterlogin")
    public String loginAdmin(@ModelAttribute Admin admin, HttpSession session, Model model)
    {
        Admin dbAdmin = adminRepository.findByEmail(admin.getEmail());
        if (dbAdmin != null && dbAdmin.getPassword().equals(admin.getPassword())) {
            session.setAttribute("adminEmail", dbAdmin.getEmail());
            return "redirect:/admin/dashboard";
        }
        model.addAttribute("error", "Invalid email or password!");
        return "login";
    }

    // Dashboard
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        String email = (String) session.getAttribute("adminEmail");
        if (email == null) return "redirect:/admin/login";
        model.addAttribute("email", email);
        return "dashboard";
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "login";
    }

    // Open message form
    @GetMapping("/approve/{email}")
    public String showMailForm(@PathVariable("email") String email, Model model) {
        model.addAttribute("email", email);
        return "send_mail_form";
    }

    // Send approval mail
    @PostMapping("/send-mail")
    public String sendMail(@RequestParam String email,
                           @RequestParam String subject,
                           @RequestParam String message,
                           Model model) {
        try {
            SimpleMailMessage mailMessage = new SimpleMailMessage();
            mailMessage.setTo(email);
            mailMessage.setSubject(subject);
            mailMessage.setText(message);
            mailSender.send(mailMessage);
            model.addAttribute("success", "Mail sent successfully to " + email);
        } catch (Exception e) {
            model.addAttribute("error", "Failed to send mail: " + e.getMessage());
        }
        return "send_mail_form";
    }

}
