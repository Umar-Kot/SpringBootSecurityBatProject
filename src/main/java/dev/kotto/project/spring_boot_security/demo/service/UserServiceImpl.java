package dev.kotto.project.spring_boot_security.demo.service;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.Roles;
import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import dev.kotto.project.spring_boot_security.demo.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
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
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }

    @Override
    public List<User> getUsers() {
        return userRepository.findAll()
                .stream()
                .filter(user -> user.getDeletedAt() == null)
                .collect(Collectors.toList());
    }

    @Override
    public List<User> getDeletedUsers() {
        return userRepository.findAll()
                .stream()
                .filter(user -> user.getDeletedAt() != null)
                .collect(Collectors.toList());
    }

    @Override
    public User getUser(int id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElse(null);
    }

    @Override
    public void save(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepository.findByName(Roles.USER); // where it comes from?
        if (role != null) {
            Set<Role> roles = new HashSet<>();
            roles.add(role);
            user.setRoles(roles);
        } else System.out.println("role is null");
        System.out.println("Saving user with roles: " + user.getRoles());
        userRepository.save(user);
    }
//    @Override
//    public User save(User user) {
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
//        return userRepository.save(user);
//    }

    @Override
    public void update(int id, User user) {
        user.setId(id);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        Role role = roleRepository.findByName(Roles.USER); // where it comes from?
        if (role != null) {
            Set<Role> roles = new HashSet<>();
            roles.add(role);
            user.setRoles(roles);
        } else System.out.println("role is null");
        System.out.println("Saving user with roles: " + user.getRoles());
        userRepository.save(user);
    }

    @Override
    public void delete(int id) {
        userRepository.deleteById(id);
    }

    @Override
    public void softDelete(int id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            user.setDeletedAt(LocalDateTime.now());
            userRepository.save(user);
        }
    }
    @Override
    public void restoreUser(int id) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setDeletedAt(null);
            userRepository.save(user);
        }
    }

    @Override
    public void assignRoleToUser(int user_id, int role_id) {
        Optional<User> optionalUser = userRepository.findById(user_id);
        Optional<Role> optionalRole = roleRepository.findById(role_id);

        if (optionalUser.isPresent() && optionalRole.isPresent()) {
            User user = optionalUser.get();
            Role role = optionalRole.get();
            user.getRoles().add(role);
            userRepository.save(user);
        }
    }
}