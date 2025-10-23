package classes;

import java.util.List;

public interface UserDao {
    User findByLogin(String login);
    java.util.List<User> getAll();
    void save(User user);
}

