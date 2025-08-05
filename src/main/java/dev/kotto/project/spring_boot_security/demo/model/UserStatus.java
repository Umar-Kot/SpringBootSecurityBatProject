package dev.kotto.project.spring_boot_security.demo.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum UserStatus {
    ACTIVE,
    DELETED;
}
