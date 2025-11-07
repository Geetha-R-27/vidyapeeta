package jsp.com.vidyapeeta.Dto;


import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    @Size(min = 5, max = 30, message = "* Enter between 5 to 30 charecters")
    private String name;
    @Email(message = "* Enter Proper Email Format")
    @NotEmpty(message = "* It is Required Field")
    private String email;
    @DecimalMin(value = "6000000000", message = "* Enter Proper Mobile Number")
    @DecimalMax(value = "9999999999", message = "* Enter Proper Mobile Number")
    @NotNull(message = "* It is Reqired")
    private Long mobile;
    @NotEmpty(message = "* It is Reqired")
    private String role;
    @Pattern(regexp = "^.*(?=.{8,})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Enter atleast 8 charecters containing uppercase, lowercase, number and special charecter")
    private String password;
    @Pattern(regexp = "^.*(?=.{8,})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Enter atleast 8 charecters containing uppercase, lowercase, number and special charecter")
    private String confirmPassword;
    @AssertTrue(message = "* Check terms and continue")
    private boolean terms;
}
