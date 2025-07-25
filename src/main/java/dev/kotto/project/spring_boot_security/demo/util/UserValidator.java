package dev.kotto.project.spring_boot_security.demo.util;

import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.service.UserServiceImpl;
import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

@Component
public class UserValidator implements Validator {

    private final UserServiceImpl userServiceImpl;

    public UserValidator(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return User.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        User user = (User) target;
        if (userServiceImpl.findByEmail(user.getEmail()) != null) {
            errors.rejectValue("email", "", "Email already exists");
        }
        if (user.getPassword() == null || user.getPassword().length() < 6) {
            errors.rejectValue("password", "", "");
        }
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            errors.rejectValue("name", "", "");
        }
        if (user.getAge() < 12) {
            errors.rejectValue("age", "", "");
        }
    }
}
