package classes;

import java.util.List;

public interface RoomDao {
    void save(Room room);
    List<Room> getAll();
}

