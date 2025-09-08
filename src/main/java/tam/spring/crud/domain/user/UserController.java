package tam.spring.crud.domain.user;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tam.spring.crud.domain.user.dto.UserCreationDto;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public User createUser(@RequestBody UserCreationDto req) {
        return userService.createUser(req);
    }
}
