package dev.kotto.project.spring_boot_security.demo.controllers;

import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import dev.kotto.project.spring_boot_security.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@Controller
@RequestMapping("/admin")
public class AdminController {

    private final RoleRepository roleRepository;
    private final UserService userService;

    @GetMapping
    public String adminDashBoard() {
        return "/admin/admin_dashboard";
    }

    @GetMapping("/users")
    public String getUsers(Model model) {
        List<User> users = userService.getUsers();
        model.addAttribute("users", users);
        return "/admin/admin_users";
    }

    @GetMapping("/users/deleted")
    public String getDeletedUsers(Model model) {
        model.addAttribute("users", userService.getDeletedUsers());
        return "/admin/admin_deleted_users";
    }

    @GetMapping("/user/{id}")
    public String getUser(@PathVariable("id") Long id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        model.addAttribute("registrationDate", user.getCreatedAt());
        model.addAttribute("deletionDate", user.getDeletedAt());
        model.addAttribute("roles", user.getRoles());
        System.out.println("ROLES: " + user.getRoles());
        return "/admin/admin_user_view";
    }

    @GetMapping("/user/{id}/update")
    public String updateUserForm(@PathVariable("id") Long id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        return "/admin/admin_user_update";
    }

    @PostMapping("/user/update")
    public String updateUser(@ModelAttribute("user") User user) {
        userService.update(user);

        return "redirect:/admin/user/" + user.getId();
    }

    @PostMapping("/user/{id}/delete")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.softDelete(id);
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete/permanent")
    public String deleteUserPermanently(@RequestParam("id") Long id) {
        userService.delete(id);
        return "redirect:/admin/users/deleted";
    }

    @PostMapping("/user/{id}/restore")
    public String restoreUser(@PathVariable Long id) {
        userService.restoreUser(id);
        return "redirect:/admin/user/" + id;
    }

    @PostMapping("/assign_role")
    public String addRole(@RequestParam("user_id") Long user_id,
                          @RequestParam("role_id") Long role_id) {
        userService.assignRoleToUser(user_id, role_id);
        return "redirect:/admin/user/" + user_id;
    }

    @GetMapping("/user/new")
    public String createUserForm(Model model) {
        model.addAttribute("user", new User());
        return "/admin/admin_user_create";
    }

    @PostMapping("/user/create")
    public String createUser(@ModelAttribute("user") @Valid User user, BindingResult result) {
        if (result.hasErrors()) {
            return "/admin/admin_user_create";
        }
        userService.save(user);
        return "redirect:/admin/users";
    }
}


