package com.example.StartUpProject.repository;



import com.example.StartUpProject.model.Application;
import com.example.StartUpProject.model.Startup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStartup(Startup startup);
}