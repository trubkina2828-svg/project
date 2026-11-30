package ru.example.productstore.controller;

import ru.example.productstore.user.UserRepository;
import ru.example.productstore.user.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserRepository userRepository;
    private final UserService userService;

    public UserController(
            UserRepository userRepository,
            UserService userService) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @GetMapping("/users")
    public String showUsers(
            Model model,
            Authentication authentication) {

        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("currentUsername",
                authentication.getName());

        return "users";
    }

    @PostMapping("/users/change-role")
    public String changeUserRole(
            @RequestParam Long userId,
            @RequestParam String role,
            Authentication authentication,
            Model model) {

        var user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Пользователь не найден"));

        if (user.getUsername().equals(authentication.getName())
                && !role.equals("ADMIN")) {

            model.addAttribute("users", userRepository.findAll());
            model.addAttribute("currentUsername",
                    authentication.getName());
            model.addAttribute("error",
                    "Нельзя снять роль администратора со своей учетной записи");

            return "users";
        }

        userService.changeUserRole(userId, role);

        return "redirect:/users";
    }
}
