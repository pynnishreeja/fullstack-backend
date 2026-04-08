package com.erp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;

import com.erp.model.User;
import com.erp.repository.UserRepository;

@SpringBootApplication(scanBasePackages = "com.erp") // ✅ ADD THIS
public class ErpBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ErpBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner init(UserRepository repo) {
        return args -> {
            repo.save(new User("student@example.com", "student123", "student"));
            repo.save(new User("teacher@example.com", "teacher123", "teacher"));
            repo.save(new User("admin@gmail.com", "admin123", "admin"));
        };
    }
}