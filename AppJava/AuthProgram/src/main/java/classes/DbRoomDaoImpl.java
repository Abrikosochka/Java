package classes;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DbRoomDaoImpl implements RoomDao {
    private final Db db;

    public DbRoomDaoImpl(String dbPath) {
        this.db = new Db(dbPath);
        this.db.ensureSchema();
    }

    @Override
    public void save(Room room) {
        String sql = "INSERT INTO rooms(number, area, guests, photo) VALUES(?, ?, ?, ?)";
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, room.getNumber());
            ps.setDouble(2, room.getArea());
            ps.setInt(3, room.getGuests());
            if (room.getPhoto() != null) {
                ps.setBytes(4, room.getPhoto());
            } else {
                ps.setNull(4, Types.BLOB);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("DB save room error: " + e.getMessage());
        }
    }

    @Override
    public List<Room> getAll() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT id, number, area, guests, photo FROM rooms ORDER BY id DESC";
        try (Connection conn = db.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Room(
                        rs.getInt("id"),
                        rs.getString("number"),
                        rs.getDouble("area"),
                        rs.getInt("guests"),
                        rs.getBytes("photo")
                ));
            }
        } catch (SQLException e) {
            System.out.println("DB getAll rooms error: " + e.getMessage());
        }
        return list;
    }
}

