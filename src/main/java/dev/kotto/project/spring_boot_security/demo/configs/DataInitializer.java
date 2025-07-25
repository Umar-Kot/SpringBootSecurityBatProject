package dev.kotto.project.spring_boot_security.demo.configs;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.Roles;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {
        if (roleRepository.findAll().isEmpty()) {
            roleRepository.save(Role.builder().name(Roles.ADMIN).build());
            roleRepository.save(Role.builder().name(Roles.USER).build());
        }
    }
}
