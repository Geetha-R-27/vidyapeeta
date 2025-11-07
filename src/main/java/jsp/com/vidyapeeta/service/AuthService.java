package jsp.com.vidyapeeta.service;

import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import jakarta.servlet.http.HttpSession;
import jsp.com.vidyapeeta.Dto.UserDto;
import jsp.com.vidyapeeta.entity.User;

public interface AuthService {

    String register(UserDto userDto, BindingResult result, HttpSession session);

    String loadRegister(UserDto userDto, ModelMap map);

    String confirmOtp(int otp, HttpSession session);

    String login(String user, String password, HttpSession session);

    User getLoggedInUser(HttpSession session);

    User getLoggedInAdmin(HttpSession session);

    String logout(HttpSession session);

}
