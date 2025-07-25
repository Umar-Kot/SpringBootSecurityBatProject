package dev.kotto.project.spring_boot_security.demo.controllers;

import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.service.UserServiceImpl;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@AllArgsConstructor
@Controller
public class UserController {

    private final UserServiceImpl userServiceImpl;

    @GetMapping("/users")
    public String getUsers(Model model) {
        model.addAttribute("users", userServiceImpl.getUsers());
        return "users/get_users";
    }

    @GetMapping("/user")
    public String getUser(@RequestParam("id") int id, Model model) {
        User user = userServiceImpl.getUser(id);
        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        return "users/get_user";
    }
    @GetMapping("/save")
    public String showSaveForm(Model model) {
        model.addAttribute("user", new User());
        return "users/save_user";
    }
    @PostMapping("/save")
    public String saveUser(@ModelAttribute("user") @Valid User user, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "users/save_user";
        }
        userServiceImpl.save(user);
        return "redirect:/users";
    }
    @GetMapping("/update")
    public String showUpdateForm(@RequestParam("id") int id, Model model) {
        model.addAttribute("user", userServiceImpl.getUser(id));
        return "users/update_user";
    }
    @PostMapping("/update")
    public String updateUser(@ModelAttribute("user") @Valid User user, @RequestParam("id") int id, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "users/update_user";
        }
        userServiceImpl.update(id, user);
        return "redirect:/users";
    }
    @PostMapping("/delete")
    public String deleteUser(@RequestParam("id") int id) {
        userServiceImpl.delete(id);
        return "redirect:/users";
    }
    @PostMapping("/users/delete")
    public String softDeleteUser(@RequestParam("id") int id) {
        userServiceImpl.softDelete(id);
        return "redirect:/users";
    }
}
