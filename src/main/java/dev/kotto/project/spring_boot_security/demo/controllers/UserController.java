package dev.kotto.project.spring_boot_security.demo.controllers;

import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

@AllArgsConstructor
@Controller
public class UserController {

    private final UserService userService;

    @GetMapping("/user")
    public String viewOwnProfile(Model model, Principal principal) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        return "/users/get_user";
    }

    @GetMapping("/update")
    public String showUpdateForm(Principal principal, Model model) {
        User user = userService.findByEmail(principal.getName());
        model.addAttribute("user", user);
        return "users/update_user";
    }
    @PostMapping("/update")
    public String updateUser(@ModelAttribute("user") @Valid User user, BindingResult bindingResult, Principal principal) {
        if (bindingResult.hasErrors()) {
            return "users/update_user";
        }
        User currentUser = userService.findByEmail(principal.getName());
        userService.update(user);
        return "redirect:/user";
    }
}
