package dev.kotto.project.spring_boot_security.demo.service;

import dev.kotto.project.spring_boot_security.demo.model.User;
import java.util.List;

public interface UserService {

    User findByEmail(String email);

    List<User> getUsers();

    List<User> getDeletedUsers();

    User getUser(Long id);

    void save(User user);

    void update(User user);

    void delete(Long id);

    void softDelete(Long id);

    void restoreUser(Long id);

    void assignRoleToUser(Long user_id, Long role_id);
}
