package sdams.data;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import sdams.admin.model.AdminUserRecord;
import sdams.util.FileHandler;

/** Reads and preserves the group's ten-column users.txt format. */
public class UserRepository {
    public List<String> readLines() {
        return FileHandler.readLines("users.txt");
    }

    public List<AdminUserRecord> loadUsers() throws IOException {
        List<AdminUserRecord> users = new ArrayList<>();
        List<String> lines = readLines();
        if (lines.isEmpty()) {
            throw new IOException("Could not read users.txt");
        }
        int lineNumber = 0;
        for (String line : lines) {
            lineNumber++;
            String[] fields = line.split("\\|", -1);
            if (fields.length != 10) {
                throw new IOException("Expected 10 user fields at line " + lineNumber);
            }
            users.add(new AdminUserRecord(fields));
        }
        return users;
    }

    public void saveUsers(List<AdminUserRecord> users) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        for (AdminUserRecord user : users) {
            String[] fields = user.toFields();
            for (String field : fields) {
                if (field == null || field.contains("|")
                        || field.contains("\n") || field.contains("\r")) {
                    throw new IOException("User fields cannot contain | or line breaks.");
                }
            }
            lines.add(String.join("|", fields));
        }
        FileHandler.writeLines("users.txt", lines);
    }
}
