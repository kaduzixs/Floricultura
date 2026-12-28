package floricultura._centao.controller;

import floricultura._centao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/users")
    public String createUser(String name, String email, String password) {
        userService.setName(name);
        userService.setEmail(email);
        userService.setPassword(password);
        return "User created successfully!";
    }

    @GetMapping("/users")
    public String getInfo() {
        return "Name: " + userService.getName() + ", Email: " + userService.getEmail() + ", Password: " + userService.getPassword();
    }
}
