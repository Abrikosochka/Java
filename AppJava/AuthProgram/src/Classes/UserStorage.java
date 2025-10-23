package classes;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class UserStorage {
    private String filename;
    private Gson gson;

    public UserStorage(String filename) {
        this.filename = filename;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public void saveUser(User user) {
        List<User> users = loadAllUsers();
        users.add(user);
        saveAllUsers(users);
    }

    public List<User> loadAllUsers() {
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(filename)) {
            Type userListType = new TypeToken<ArrayList<User>>(){}.getType();
            List<User> users = gson.fromJson(reader, userListType);
            return users != null ? users : new ArrayList<>();
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    private void saveAllUsers(List<User> users) {
        try (Writer writer = new FileWriter(filename)) {
            gson.toJson(users, writer);
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}