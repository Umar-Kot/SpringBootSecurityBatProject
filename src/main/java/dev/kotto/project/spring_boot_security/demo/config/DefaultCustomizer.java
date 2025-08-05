package dev.kotto.project.spring_boot_security.demo.config;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.RoleName;
import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.model.UserStatus;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import dev.kotto.project.spring_boot_security.demo.repositories.UserRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(DefaultCustomizerProperties.class)
public class DefaultCustomizer {
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final DefaultCustomizerProperties defaultCustomizerProperties;

    @PostConstruct
    public void setup() {
        createRole(RoleName.ADMIN);
        createRole(RoleName.USER);
        if (!userRepository.existsByEmail(defaultCustomizerProperties.defaultEmail())) {
            createUser();
        }
    }

    private Role createRole(RoleName roleName) {
        return roleRepository.findByName(roleName)
                .orElseGet(
                        () -> roleRepository
                                .save(Role.builder().
                                        name(roleName)
                                        .build()));
    }

    private void createUser() {
        Role role = createRole(RoleName.ADMIN);
        User user = User.builder()
                .name("Batman")
                .email(defaultCustomizerProperties.defaultEmail())
                .password(passwordEncoder.encode(defaultCustomizerProperties.defaultPass()))
                .age(20)
                .roles(Set.of(role))
                .status(UserStatus.ACTIVE)
                .build();
        userRepository.save(user);
    }
}
