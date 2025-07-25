package dev.kotto.project.spring_boot_security.demo.repositories;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    boolean existsByName(String name);
    Role findByName(Roles name);
}
