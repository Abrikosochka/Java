package classes;

import java.util.List;

// Thin service layer to avoid modifying existing AppRegAuth with encoding issues.
public class AppService {
    private final UserDao userDao;

    public AppService(UserDao userDao) {
        this.userDao = userDao;
    }

    public boolean registr(String login, String password) {
        if (userDao.findByLogin(login) != null) {
            System.out.println("User already exists");
            return false;
        }
        userDao.save(new User(login, password));
        System.out.println("Registration successful");
        return true;
    }

    public boolean auth(String login, String password) {
        User user = userDao.findByLogin(login);
        boolean ok = user != null && user.getPassword().equals(password);
        System.out.println(ok ? "Auth OK" : "Invalid credentials");
        return ok;
    }

    public List<User> getAllUsers() {
        return userDao.getAll();
    }
}

