package campusfix.manager;

import campusfix.model.Admin;
import campusfix.model.Student;
import campusfix.model.User;
import java.io.IOException;
import java.util.ArrayList;

/** Registration aur login handle karta hai. */
public class UserManager {

    private static final String FILE = "users.dat";
    private ArrayList<User> users;
    private FileManager fileManager;

    public UserManager(FileManager fileManager) {
        this.fileManager = fileManager;
        try {
            users = fileManager.load(FILE);
        } catch (IOException e) {
            System.out.println("Users load error: " + e.getMessage());
            users = new ArrayList<User>();
        }
        // Predefined admin account
        boolean adminExists = false;
        for (User u : users) {
            if (u instanceof Admin) adminExists = true;
        }
        if (!adminExists) {
            users.add(new Admin("A-001", "System Administrator", "admin", "admin123", "admin@campusfix.edu"));
            save();
        }
    }

    private void save() {
        try {
            fileManager.save(FILE, users);
        } catch (IOException e) {
            System.out.println("Users save error: " + e.getMessage());
        }
    }

    public void register(Student s) throws Exception {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(s.getUsername())) {
                throw new Exception("Ye username pehle se maujood hai.");
            }
            if (u instanceof Student && ((Student) u).getStudentId().equalsIgnoreCase(s.getStudentId())) {
                throw new Exception("Ye Student ID pehle se registered hai.");
            }
        }
        users.add(s);
        save();
    }

    public User login(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username) && u.checkPassword(password)) {
                return u;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        ArrayList<Student> list = new ArrayList<Student>();
        for (User u : users) {
            if (u instanceof Student) list.add((Student) u);
        }
        return list;
    }

    /** Password bhool jane par: username + registered email match ho to naya password set. */
    public void resetPassword(String username, String email, String newPassword) throws Exception {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                if (u instanceof Admin) {
                    throw new Exception("Admin ka password yahan se reset nahi ho sakta.");
                }
                if (!u.getEmail().equalsIgnoreCase(email)) {
                    throw new Exception("Username aur email match nahi karte.");
                }
                u.setPassword(newPassword);
                save();
                return;
            }
        }
        throw new Exception("Ye username maujood nahi hai.");
    }

    public void saveChanges() { save(); }
}
