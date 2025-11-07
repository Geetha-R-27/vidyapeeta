package jsp.com.helper;

import java.io.UnsupportedEncodingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailAuthenticationException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jsp.com.vidyapeeta.Dto.UserDto;

@Service
public class EmailHelper {

    @Autowired
    JavaMailSender mailSender;

    @Autowired
    TemplateEngine templateEngine;

    @Value("${spring.mail.username}")
    String fromEmail;

    public void sendOtp(int otp, UserDto userDto) {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        try {
            helper.setTo(userDto.getEmail());
            helper.setFrom(fromEmail, "Vidyapeeta APP");
            helper.setSubject("Otp Verification");
            Context context = new Context();
            context.setVariable("otp", otp);
            context.setVariable("username", userDto.getName());
            String body = templateEngine.process("email-template.html", context);
            helper.setText(body, true);
            mailSender.send(message);
        } 
        catch (MessagingException | UnsupportedEncodingException | MailAuthenticationException e ) {
            System.out.println(otp);
            System.out.println("Not able to Send OTP");
            // e.printStackTrace();
        }

    }
}
