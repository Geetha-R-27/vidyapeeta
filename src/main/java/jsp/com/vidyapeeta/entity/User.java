package jsp.com.vidyapeeta.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jsp.com.vidyapeeta.Dto.Role;
import jsp.com.vidyapeeta.Dto.UserDto;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Entity
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String password;
    private String email;
    private Long mobile;
    @Enumerated(EnumType.STRING)
    private Role role;

    public User(UserDto dto) {
        this.name = dto.getName();
        this.email = dto.getEmail();
        this.mobile = dto.getMobile();
        this.role = Role.valueOf(dto.getRole());
        this.password = AES.encrypt(dto.getPassword());
    }
}
