package com.example.StartUpProject.model;




import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "startups")
public class Startup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String startupName;
    private String founderName;

    @Column(unique = true, nullable = false)
    private String email;

    private String mobile;
    private String domain;

    @Column(length = 2000)
    private String ideaDetails;

    @Column(length = 2000)
    private String aiEvaluation;

    private Double aiScore;

   // private String assignedMentor;

    // plain password (no encryption) — for learning/demo only
    private String password;

    private String status = "PENDING";

    private LocalDateTime registrationDate = LocalDateTime.now();

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStartupName() { return startupName; }
    public void setStartupName(String startupName) { this.startupName = startupName; }

    public String getFounderName() { return founderName; }
    public void setFounderName(String founderName) { this.founderName = founderName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public String getIdeaDetails() { return ideaDetails; }
    public void setIdeaDetails(String ideaDetails) { this.ideaDetails = ideaDetails; }

    public String getAiEvaluation() { return aiEvaluation; }
    public void setAiEvaluation(String aiEvaluation) { this.aiEvaluation = aiEvaluation; }

    public Double getAiScore() { return aiScore; }
    public void setAiScore(Double aiScore) { this.aiScore = aiScore; }

    //public String getAssignedMentor() { return assignedMentor; }
    //public void setAssignedMentor(String assignedMentor) { this.assignedMentor = assignedMentor; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
}