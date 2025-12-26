package com.digiskill.academy.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.digiskill.academy.entity.Workshop;
import com.digiskill.academy.repository.WorkshopRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner load(WorkshopRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(new Workshop(
                        "Digiskill Academy",
                        "Saturday, November 15th, 2025",
                        "4 Weeks",
                        "7:00 PM - 8:30 PM IST",
                        "Live Online",
                        20
                ));
            }
        };
    }
}
