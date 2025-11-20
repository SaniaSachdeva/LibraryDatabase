package ca.sheridancollege.sania.controllers;

import ca.sheridancollege.sania.beans.User;
import ca.sheridancollege.sania.database.DatabaseAccess;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class RegisterController {

    private final DatabaseAccess da;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String showRegister(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(@ModelAttribute User user, Model model) {

        // encode and store
        user.setEncryptedpassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(true);
        da.addUser(user);

        Long userId = da.findUserIdByEmail(user.getEmail());
        da.addRoleToUser(userId, 2L);   // 2 = ROLE_USER

        return "redirect:/login";
    }
}

