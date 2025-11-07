package jsp.com.vidyapeeta.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import jsp.com.vidyapeeta.service.AuthService;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    AuthService authService;

    @GetMapping("/home")
    public String loadHome(HttpSession session) {
        authService.getLoggedInAdmin(session);
        return "admin-home.html";
    }
}
