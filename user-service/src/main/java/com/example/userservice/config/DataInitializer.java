package com.example.userservice.config;

import com.example.userservice.entity.User;
import com.example.userservice.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", "admin", "admin@Cesar AC.tech", "ADMIN"));
            userRepository.save(new User("user", "user", "user@gmail.com", "USER"));
            System.out.println("✅ Usuarios de ejemplo creados (admin/admin, user/user)");
        }
    }
}
