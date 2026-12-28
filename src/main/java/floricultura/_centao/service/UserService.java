package floricultura._centao.service;

import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
public class UserService{

    private String name;
    private String password;
    private String email;

    public UserService() {}

    public UserService(String name, String password, String email) {
        this.name = name;
        this.password = password;
        this.email = email;
    }

}
