package jsp.com.vidyapeeta.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jsp.com.vidyapeeta.Dto.UserDto;
import jsp.com.vidyapeeta.service.AuthService;


@Controller
public class AuthController {

    @Autowired
    AuthService authService;

    @GetMapping("/")
    public String loadMain() {
        return "home.html";
    }

    @GetMapping("/register")
    public String loadRegister(UserDto userDto, ModelMap map) {
        return authService.loadRegister(userDto, map);
    }

    @PostMapping("/register")
    public String register(@ModelAttribute @Valid UserDto userDto, BindingResult result, HttpSession session) {
        return authService.register(userDto, result, session);
    }

    @GetMapping("/otp")
    public String loadOtpPage() {
        return "otp.html";
    }

    @PostMapping("/otp")
    public String verifyOtp(@RequestParam int otp, HttpSession session) {
        return authService.confirmOtp(otp, session);
    }

    @GetMapping("/login")
    public String loadLogin() {
        return "login.html";
    }

    @PostMapping("/login")
    public String login(@RequestParam String user, @RequestParam String password, HttpSession session) {
        return authService.login(user, password, session);
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        return authService.logout(session);
    }
    @GetMapping("/teacher")
    public String loadTeacherPage() {
        return "Teacher.html";
    }
}

