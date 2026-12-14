package campusfix.model;

import java.io.Serializable;
import java.security.MessageDigest;

/**
 * User = abstract PARENT class (Abstraction + Inheritance).
 * Student aur Admin isse inherit karte hain.
 * Serializable hai taake object file mein save ho sake.
 */
public abstract class User implements Serializable {

    private static final long serialVersionUID = 1L;

    // Encapsulation: sab variables private
    private String userId;
    private String name;
    private String username;
    private String passwordHash;
    private String email;

    public User(String userId, String name, String username, String password, String email) {
        this.userId = userId;
        this.name = name;
        this.username = username;
        this.passwordHash = hash(password);
        this.email = email;
    }

    // Abstract methods: har child apna version likhega (Polymorphism)
    public abstract void displayDashboard();
    public abstract String getRole();

    // Password ko SHA-256 se hash karte hain, plain text save nahi hota
    private static String hash(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(text.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return text;
        }
    }

    public boolean checkPassword(String plainPassword) {
        return passwordHash.equals(hash(plainPassword));
    }

    public void setPassword(String newPassword) {
        this.passwordHash = hash(newPassword);
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}
