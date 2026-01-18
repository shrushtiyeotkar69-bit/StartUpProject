package com.example.StartUpProject.service;



import com.example.StartUpProject.model.Startup;
import com.example.StartUpProject.repository.StartupRepository;
import org.springframework.stereotype.Service;



@Service
public class StartupService {

    private final StartupRepository startupRepo;

    public StartupService(StartupRepository startupRepo) {
        this.startupRepo = startupRepo;
    }

    // Register and save startup with plain password
    public Startup registerStartup(Startup s, String rawPassword) {
        s.setPassword(rawPassword); // plain text — demo only
        return startupRepo.save(s);
    }

    // Simple login: match email and plain password
    public Startup login(String email, String rawPassword) {
        Startup s = startupRepo.findByEmail(email);
        if (s == null) return null;
        if (s.getPassword() != null && s.getPassword().equals(rawPassword)) return s;
        return null;
    }
}