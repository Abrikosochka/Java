package classes;

import java.util.List;

public interface UserDao {
    User findByLogin(String login);
    List<User> getAll();
    void save(User user);
}