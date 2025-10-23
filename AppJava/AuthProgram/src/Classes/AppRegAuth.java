package classes;

import java.util.List;

public class AppRegAuth {
    private UserDao userDao;

    public AppRegAuth(String filename) {
        this.userDao = new UserDaoImpl(filename);
    }

    public boolean registr(String login, String password) {
        if (userDao.findByLogin(login) != null) {
            System.out.println("Пользователь уже существует!");
            return false;
        }
        
        User newUser = new User(login, password);
        userDao.save(newUser);
        
        System.out.println("Регистрация успешна!");
        return true;
    }

    public boolean auth(String login, String password) {
        User user = userDao.findByLogin(login);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Вход выполнен!");
            return true;
        }
        System.out.println("Неверный логин или пароль!");
        return false;
    }

    public void showAllUsers() {
        List<User> users = userDao.getAll();
        if (users.isEmpty()) {
            System.out.println("Нет пользователей");
            return;
        }
        
        System.out.println("Все пользователи:");
        for (User user : users) {
            System.out.println("Логин: " + user.getLogin() + ", Пароль: " + user.getPassword());
        }
    }
}