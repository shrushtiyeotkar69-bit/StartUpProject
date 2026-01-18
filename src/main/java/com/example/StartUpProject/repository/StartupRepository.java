package com.example.StartUpProject.repository;



import com.example.StartUpProject.model.Startup;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StartupRepository extends JpaRepository<Startup, Long> {
    Startup findByEmail(String email);
    String deleteByMobile(String mobile);
}