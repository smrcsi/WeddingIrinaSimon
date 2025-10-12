package wedding.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Value("${wedding.access.password}")
    private String weddingPassword;

    @GetMapping("/login")
    public String loginPage() {
        return "pages/auth/login";
    }

    @PostMapping("/login")
    public String authenticate(@RequestParam("password") String password,
                             HttpSession session,
                             Model model) {
        if (weddingPassword.equals(password)) {
            session.setAttribute("authenticated", true);
            return "redirect:/home";
        } else {
            model.addAttribute("error", "Incorrect password. Please try again.");
            return "pages/auth/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
