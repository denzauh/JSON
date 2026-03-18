package org.example;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;

public class StorageManager {

    private static final ObjectMapper mapper = new ObjectMapper();
    private static final File FILE = new File("profile.json");

    public static void save(UserProfile profile) {
        try {
            mapper.writeValue(FILE, profile);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static UserProfile load() {
        try {
            if (FILE.exists()) {
                return mapper.readValue(FILE, UserProfile.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}