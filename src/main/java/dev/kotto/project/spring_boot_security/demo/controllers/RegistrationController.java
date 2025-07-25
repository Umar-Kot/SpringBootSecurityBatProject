package dev.kotto.project.spring_boot_security.demo.controllers;

import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.repositories.UserRepository;
import dev.kotto.project.spring_boot_security.demo.service.UserService;
import dev.kotto.project.spring_boot_security.demo.util.UserValidator;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@AllArgsConstructor
@Controller
public class RegistrationController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserValidator userValidator;
    private final UserService userService;

    @GetMapping("/registration")
    public String showRegistrationForm(@ModelAttribute("user") User user) {
        return "registration";
    }
    @PostMapping("/registration")
    public String registration(@ModelAttribute("user") @Valid User user,  BindingResult result) {
        userValidator.validate(user, result);
        if (result.hasErrors()) {
            System.out.println("Ошибки валидации:");
            result.getAllErrors().forEach(e -> System.out.println(e.toString()));
            return "registration";
        }
        userService.save(user);
        return "redirect:/login";
    }
}
