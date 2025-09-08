package tam.spring.crud.domain.user;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tam.spring.crud.domain.user.dto.UserCreationDto;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean isEmailExist(String email) {
        return userRepository.existsByEmail(email);
    }

    public User createUser(UserCreationDto req) {
        if (isEmailExist(req.getEmail())) {
            throw new RuntimeException("Email is already exist");
        }
        String hassPass = passwordEncoder.encode(req.getPassWord());

        User user = new User();
        user.name = req.getName();
        user.email = req.getEmail();
        user.passWord = hassPass;

        return userRepository.save(user);


    }


}
