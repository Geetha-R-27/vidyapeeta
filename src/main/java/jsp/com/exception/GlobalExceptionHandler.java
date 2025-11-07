package jsp.com.exception;


import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpSession;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotLoggedInException.class)
    public String handle(UserNotLoggedInException exception,HttpSession session) {
        session.setAttribute("fail", "Invalid Session, Login First");
        return "redirect:/login";
    }
}
