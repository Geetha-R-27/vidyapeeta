package jsp.com.vidyapeeta.service.implementation;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import jakarta.servlet.http.HttpSession;
import jsp.com.exception.UserNotLoggedInException;
import jsp.com.helper.EmailHelper;
import jsp.com.vidyapeeta.Dto.Role;
import jsp.com.vidyapeeta.Dto.UserDto;
import jsp.com.vidyapeeta.entity.AES;
import jsp.com.vidyapeeta.entity.User;
import jsp.com.vidyapeeta.repository.UserRepository;
import jsp.com.vidyapeeta.service.AuthService;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    UserRepository userRepository;

   @Autowired
   Random random;

    @Autowired
    EmailHelper emailHelper;

    @Override
    public String loadRegister(UserDto userDto, ModelMap map) {
        map.put("userDto", userDto);
        return "register.html";
    }

    @Override
    public String register(UserDto userDto, BindingResult result, HttpSession session) {
        
    
        if (!userDto.getPassword().equals(userDto.getConfirmPassword()))
            result.rejectValue("confirmPassword", "error.confirmPassword",
                    "* Password and confirmPassword should be matching");

        if (userRepository.existsByEmail(userDto.getEmail()))
            result.rejectValue("email", "error.email", "* Email already Exists");

        if (userRepository.existsByMobile(userDto.getMobile()))
            result.rejectValue("mobile", "error.mobile", "* Mobile Number already Exists");

        if (result.hasErrors())
            return "register.html";
        else {
            int otp = otp();
            emailHelper.sendOtp(otp, userDto);
            session.setAttribute("otp", otp);
            session.setAttribute("userDto", userDto);
            session.setAttribute("pass", "Otp Sent Success");
            return "redirect:/otp";
        }
    }

    private int otp() {
        return random.nextInt(100000, 1000000);
    }

    @Override
    public String confirmOtp(int otp, HttpSession session) {
        int genOtp = (int) session.getAttribute("otp");
        if (genOtp == otp) {
            UserDto dto = (UserDto) session.getAttribute("userDto");
            User user = new User(dto);
            userRepository.save(user);
            session.setAttribute("pass", "Account Create Success");
            return "redirect:/";
        } else {
            session.setAttribute("fail", "Invalid OTP, Try Again");
            return "redirect:/otp";
        }
    }

    @Override
    public String login(String user, String password, HttpSession session) {
        User u = null;
        try {
            long mobile = Long.parseLong(user);
            u = userRepository.findByMobile(mobile);
            
        } catch (NumberFormatException e) {
            String email = user;
            u = userRepository.findByEmail(email);
        }

        if (u == null) {
            session.setAttribute("fail", "Invalid Email or Mobile");
            return "redirect:/login";
        } else {
            if (AES.decrypt(u.getPassword()).equals(password)) {
                session.setAttribute("user", u);
                if (u.getRole().equals(Role.ADMIN)) {
                    session.setAttribute("pass", "Login Success as Admin, Welcome ");
                    return "redirect:/admin/home";
                } else {
                    session.setAttribute("pass", "Login Success as User");
                    return "redirect:/user/home";
                }
            } else {
                session.setAttribute("fail", "Invalid Password");
                return "redirect:/login";
            }
        }

    }

    @Override
    public User getLoggedInUser(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            if (user.getRole().equals(Role.USER))
                return user;
        }
        throw new UserNotLoggedInException();
    }

    @Override
    public User getLoggedInAdmin(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            if (user.getRole().equals(Role.ADMIN))
                return user;
        }
        throw new UserNotLoggedInException();
    }

    @Override
    public String logout(HttpSession session) {
        session.removeAttribute("user");
        session.setAttribute("pass", "Logged out Successfully");
        return "redirect:/login";
    }
}
