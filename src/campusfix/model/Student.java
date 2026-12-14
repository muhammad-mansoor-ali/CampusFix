package campusfix.model;

import campusfix.gui.StudentDashboard;

/** Student, User ka child class hai (extends). */
public class Student extends User {

    private static final long serialVersionUID = 1L;

    private String studentId;
    private String department;

    public Student(String studentId, String name, String username,
                   String password, String email, String department) {
        super(studentId, name, username, password, email); // parent constructor
        this.studentId = studentId;
        this.department = department;
    }

    public String getStudentId() { return studentId; }
    public String getDepartment() { return department; }

    // Method overriding: Student ka apna dashboard
    @Override
    public void displayDashboard() {
        new StudentDashboard(this).setVisible(true);
    }

    @Override
    public String getRole() { return "Student"; }
}
