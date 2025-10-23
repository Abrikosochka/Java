package classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbUserDaoImpl implements UserDao {
    private final Db db;

    public DbUserDaoImpl(String dbPath) {
        this.db = new Db(dbPath);
        this.db.ensureSchema();
    }

    @Override
    public User findByLogin(String login) {
        String sql = "SELECT login, password FROM users WHERE login = ?";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new User(rs.getString("login"), rs.getString("password"));
                }
            }
        } catch (SQLException e) {
            System.out.println("DB findByLogin error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<User> getAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT login, password FROM users ORDER BY login";
        try (Connection conn = db.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new User(rs.getString("login"), rs.getString("password")));
            }
        } catch (SQLException e) {
            System.out.println("DB getAll error: " + e.getMessage());
        }
        return list;
    }

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users(login, password) VALUES(?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getLogin());
            ps.setString(2, user.getPassword());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB save error: " + e.getMessage());
        }
    }
}

