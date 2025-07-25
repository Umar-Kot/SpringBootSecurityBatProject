package dev.kotto.project.spring_boot_security.demo.controllers;

import dev.kotto.project.spring_boot_security.demo.model.Role;
import dev.kotto.project.spring_boot_security.demo.model.Roles;
import dev.kotto.project.spring_boot_security.demo.model.User;
import dev.kotto.project.spring_boot_security.demo.repositories.RoleRepository;
import dev.kotto.project.spring_boot_security.demo.service.UserService;
import dev.kotto.project.spring_boot_security.demo.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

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
    public String getUser(@PathVariable("id") int id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        model.addAttribute("registrationDate", user.getCreatedAt());
        model.addAttribute("deletionDate", user.getDeletedAt());
        model.addAttribute("roles", user.getRoles());
        System.out.println("ROLES: " + user.getRoles());
        return "/admin/admin_user_view";
    }
    @GetMapping("/user/{id}/update")
    public String updateUserForm(@PathVariable("id") int id, Model model) {
        User user = userService.getUser(id);
        model.addAttribute("user", user);
        return "/admin/admin_user_update";
    }
    @PostMapping("/user/{id}/update")
    public String updateUser(@PathVariable("id") int id,
                             @ModelAttribute("user") User user) {
        userService.update(id, user);
        return "redirect:/admin/user/" + id;
    }
    @PostMapping("/user/{id}/delete")
    public String deleteUser(@PathVariable("id") int id) {
        userService.softDelete(id);
        return "redirect:/admin/users";
    }
    @PostMapping("/user/{id}/restore")
    public String restoreUser(@PathVariable int id) {
        userService.restoreUser(id);
        return "redirect:/admin/user/" + id;
    }
    @GetMapping("/roles")
    public String rolePage(Model model) {
        model.addAttribute("roles", roleRepository.findAll());
        return "/admin/admin_roles";
    }
    @PostMapping("/assign_role")
    public String addRole(@ModelAttribute("roles") @RequestParam("user_id") int user_id, @RequestParam("role_id") int role_id) {
        userService.assignRoleToUser(user_id, role_id);
        return "redirect:/admin/users";
    }
//    @PostMapping("/roles/{id}/delete")
//    public String deleteRole(@PathVariable Integer id) {
//        roleService.deleteRoleById(id);
//        return "redirect:/admin/admin_roles";
//    }
}


