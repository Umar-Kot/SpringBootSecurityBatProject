package dev.kotto.project.spring_boot_security.demo.service;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.RoleName;
import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.model.UserStatus;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import dev.kotto.project.spring_boot_security.demo.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor
@Service
@Transactional
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public boolean userExists(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User with email: " + email + " wasn't found."));
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAllByStatus(UserStatus.ACTIVE);
    }

    @Override
    public List<User> getDeletedUsers() {
        return userRepository.findAllByStatus(UserStatus.DELETED);
    }

    @Override
    public User getUser(Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElseThrow(() -> new UsernameNotFoundException("User with id: " + id + " wasn't found."));
    }

    private String encodePassword(String password) {
        return passwordEncoder.encode(password);
    }

    @Override
    public void save(User user) {
        String encodedPassword = encodePassword(user.getPassword());
        user.setPassword(encodedPassword);
        setDefaultRole(user);
        userRepository.save(user);
    }

    @Override
    public void update(User user) {
        String encodedPassword = encodePassword(user.getPassword());
        user.setPassword(encodedPassword);
        if (user.getRoles() == null || user.getRoles().isEmpty()) {
            setDefaultRole(user);
        }
        log.debug("Updating user with id: {} with roles: {}", user.getId(), user.getRoles());
        userRepository.save(user);
    }

    private void setDefaultRole(User user) {
        log.debug("Setting default role for user with id: {} ", user.getId());
        Role role = roleRepository.findByName(RoleName.USER).orElseThrow();
        Set<Role> roles = new HashSet<>(1);
        roles.add(role);
        user.setRoles(roles);
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public void softDelete(Long id) {
        userRepository.findById(id).ifPresent(user -> {
            log.debug("Deleting user with id: {} ", id);
            user.setDeletedAt(LocalDateTime.now());
            user.setStatus(UserStatus.DELETED);
            userRepository.save(user);
        });
    }

    @Override
    public void restoreUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User with id " + id + " not found"));
        if (user.getStatus() != UserStatus.DELETED) {
            throw new IllegalStateException(
                    "Cannot restore user with id " + id + " because status is: " + user.getStatus());
        }
        user.setStatus(UserStatus.ACTIVE);
        userRepository.save(user);
        log.info("User with id: {} restored successfully", id);
    }

    @Override
    public void assignRoleToUser(Long user_id, Long role_id) {
        User user = userRepository.findById(user_id).
                orElseThrow(() -> new EntityNotFoundException("User with id: " + user_id + " wasn't found" ));
        Role role = roleRepository.findById(role_id).
                orElseThrow(() -> new EntityNotFoundException("Role with id: " + role_id + " wasn't found" ));
        user.getRoles().add(role);
        userRepository.save(user);
    }
}