package dev.kotto.project.spring_boot_security.demo.repositories;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
}
