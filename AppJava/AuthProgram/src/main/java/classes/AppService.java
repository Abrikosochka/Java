package classes;

import java.util.List;

public class AppService {
    private final UserDao userDao;

    public AppService(UserDao userDao) {
        this.userDao = userDao;
    }

    public boolean registr(String login, String password) {
        if (login == null || login.isBlank() || password == null || password.isBlank()) {
            return false;
        }
        if (userDao.findByLogin(login) != null) {
            return false;
        }
        userDao.save(new User(login, password));
        return true;
    }

    public boolean auth(String login, String password) {
        User user = userDao.findByLogin(login);
        return user != null && user.getPassword().equals(password);
    }

    public List<User> getAllUsers() {
        return userDao.getAll();
    }
}

