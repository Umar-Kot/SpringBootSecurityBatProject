package dev.kotto.project.spring_boot_security.demo.repositories;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Boolean existsByName(RoleName name);
    Optional<Role> findByName(RoleName name);
}
