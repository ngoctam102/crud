package tam.spring.crud.domain.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
public class UserCreationDto {
    @NotBlank(message = "Name cannot be blank")
    String name;

    @NotBlank(message = "Email cannot be blank")
    @Email(message = "Email must is email")
    String email;
    
    @NotBlank(message = "Name cannot be blank")
    @Length(min = 6, message = "Password at least 6 characters")
    String passWord;
}
