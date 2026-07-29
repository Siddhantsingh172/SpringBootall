package in.cg.service;

import java.util.List;
import in.cg.entity.User;

public interface UserService {

    User addUser(User user);

    List<User> getAllUsers();
}