package campusfix.model;

import campusfix.gui.AdminDashboard;

/** Admin, User ka child class hai. */
public class Admin extends User {

    private static final long serialVersionUID = 1L;

    private String adminId;

    public Admin(String adminId, String name, String username, String password, String email) {
        super(adminId, name, username, password, email);
        this.adminId = adminId;
    }

    public String getAdminId() { return adminId; }

    // Method overriding: Admin ka apna dashboard
    @Override
    public void displayDashboard() {
        new AdminDashboard(this).setVisible(true);
    }

    @Override
    public String getRole() { return "Administrator"; }
}
