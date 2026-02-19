package com.example.security.initialize;

import com.example.security.repository.Role;
import com.example.security.repository.entity.UserEntity;
import com.example.security.repository.jparepository.UserRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String @NonNull ... args) {
        UserEntity user = UserEntity.builder()
            .userId("user")
            .password(passwordEncoder.encode("1234"))
            .userName("user001")
            .role(Role.USER)
            .build();

        userRepository.save(user);
    }
}
