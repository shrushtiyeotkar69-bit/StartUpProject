package com.example.StartUpProject.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Mentor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mentorName;
    private String email;
    private String expertiseDomain; // e.g. AI, FinTech, HealthTech
    private String mobile;
    private boolean available = true;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMentorName() { return mentorName; }
    public void setMentorName(String mentorName) { this.mentorName = mentorName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getExpertiseDomain() { return expertiseDomain; }
    public void setExpertiseDomain(String expertiseDomain) { this.expertiseDomain = expertiseDomain; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public boolean getAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

}
