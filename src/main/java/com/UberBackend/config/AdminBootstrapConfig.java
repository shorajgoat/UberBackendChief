package com.UberBackend.config;

import com.UberBackend.Entity.User;
import com.UberBackend.enums.Role;
import com.UberBackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    public CommandLineRunner bootstrapAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.bootstrap.admin.username:}") String username,
            @Value("${app.bootstrap.admin.password:}") String password,
            @Value("${app.bootstrap.admin.full-name:Administrator}") String fullName) {
        return args -> {
            if (username == null || username.isBlank()
                    || password == null || password.isBlank()
                    || userRepository.findByEmail(username).isPresent()) {
                return;
            }
            User admin = new User();
            admin.setName(fullName);
            admin.setEmail(username);
            admin.setPhoneNo("ADMIN-" + System.currentTimeMillis());
            admin.setRole(Role.ADMIN);
            admin.setPassword(passwordEncoder.encode(password));
            userRepository.save(admin);
        };
    }
}
