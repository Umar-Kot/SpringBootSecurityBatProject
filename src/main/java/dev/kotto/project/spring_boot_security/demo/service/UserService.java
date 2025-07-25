package dev.kotto.project.spring_boot_security.demo.service;

import dev.kotto.project.spring_boot_security.demo.model.Roles;
import dev.kotto.project.spring_boot_security.demo.model.User;
import java.util.List;

public interface UserService {

    User findByEmail(String email);

    List<User> getUsers();

    List<User> getDeletedUsers();

    User getUser(int id);

    void save(User user);

//    User save(User user);

    void update(int id, User user);

    void delete(int id);

    void softDelete(int id);

    void restoreUser(int id);

    void assignRoleToUser(int user_id, int role_id);
}
