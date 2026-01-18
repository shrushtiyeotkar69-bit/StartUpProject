package com.example.StartUpProject.model;

import org.springframework.stereotype.Service;

@Service
public class AIAnalysisService {
    public void analyzeStartupIdea(Startup startup) {
        String idea = startup.getIdeaDetails().toLowerCase();
        double score = 5.0;
        StringBuilder feedback = new StringBuilder("AI Evaluation: ");

        if (idea.contains("ai") || idea.contains("machine learning")) {
            score += 2.0;
            feedback.append("Innovative use of AI detected. ");
        }
        if (idea.contains("blockchain")) {
            score += 1.5;
            feedback.append("Blockchain adds transparency. ");
        }
        if (idea.contains("education") || idea.contains("health")) {
            score += 1.0;
            feedback.append("Addresses an important social sector. ");
        }
        if (idea.contains("app") || idea.contains("platform")  || idea.contains("software")) {
            feedback.append("Feasible to build as a digital platform. ");
        }

        // Ensure score between 0 and 10
        if (score > 10) score = 10.0;
        if (score < 0) score = 0.0;

        feedback.append("Overall potential: ").append(score >= 7 ? "High." : "Moderate.");
        startup.setAiScore(score);
        startup.setAiEvaluation(feedback.toString());
    }
}