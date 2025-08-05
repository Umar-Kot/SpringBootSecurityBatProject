package dev.kotto.project.spring_boot_security.demo.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "default-user")
public record DefaultCustomizerProperties(
        String defaultEmail,
        String defaultPass
) {
}
