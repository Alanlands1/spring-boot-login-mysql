package com.alanlands.login;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public PageController(UserRepository users, PasswordEncoder passwordEncoder) {
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/")
    String home() {
        return "home";
    }

    @GetMapping("/login")
    String login() {
        return "login";
    }

    @GetMapping("/register")
    String register() {
        return "register";
    }

    @PostMapping("/register")
    String saveUser(@RequestParam String username, @RequestParam String password) {
        boolean badName = username.isBlank() || username.length() > 50;
        boolean badPassword = password.length() < 8 || password.length() > 72;
        if (badName || badPassword) {
            return "redirect:/register?invalid";
        }
        if (users.findByUsername(username).isPresent()) {
            return "redirect:/register?taken";
        }
        users.save(new AppUser(username, passwordEncoder.encode(password)));
        return "redirect:/login?registered";
    }

    @GetMapping("/admin")
    String admin(Model model) {
        model.addAttribute("people", users.findAll());
        return "admin";
    }

    @PostMapping("/admin/delete/{id}")
    String delete(@PathVariable Long id) {
        users.deleteById(id);
        return "redirect:/admin";
    }
}
