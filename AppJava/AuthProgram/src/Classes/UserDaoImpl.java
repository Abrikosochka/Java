package classes;

import java.util.List;

public class UserDaoImpl implements UserDao {
    private UserStorage userStorage;

    public UserDaoImpl(String filename) {
        this.userStorage = new UserStorage(filename);
    }

    @Override
    public User findByLogin(String login) {
        List<User> users = userStorage.loadAllUsers();
        for (User user : users) {
            if (user.getLogin().equals(login)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<User> getAll() {
        return userStorage.loadAllUsers();
    }

    @Override
    public void save(User user) {
        userStorage.saveUser(user);
    }
}