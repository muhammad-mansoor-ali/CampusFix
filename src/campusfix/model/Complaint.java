package campusfix.model;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

/** Ek complaint ka complete record (timeline, rating aur overdue check ke saath). */
public class Complaint implements Serializable {

    private static final long serialVersionUID = 1L;

    public static final String PENDING = "Pending";
    public static final String IN_PROGRESS = "In Progress";
    public static final String RESOLVED = "Resolved";
    public static final String REJECTED = "Rejected";
    public static final String CANCELLED = "Cancelled";
    public static final String DATE_FORMAT = "dd-MM-yyyy";

    // Static counter: unique ID banane ke liye (CF-1001, CF-1002 ...)
    private static int counter = 1000;

    private String complaintId;
    private String studentUsername;
    private String studentName;
    private String title;
    private String category;
    private String location;
    private String description;
    private String priority;
    private String status;          // private: sirf updateStatus() se change hoga
    private String submissionDate;
    private String adminRemarks;
    private String imagePath;       // "" agar image nahi
    private String expectedDate;    // admin batata hai: kab tak hoga (dd-MM-yyyy)
    private ArrayList<String> history = new ArrayList<String>(); // Timeline
    private int rating;             // 0 = abhi rating nahi di
    private String feedback = "";

    public Complaint(String studentUsername, String studentName, String title,
                     String category, String location, String description,
                     String priority, String imagePath) {
        counter++;
        this.complaintId = "CF-" + counter;
        this.studentUsername = studentUsername;
        this.studentName = studentName;
        this.title = title;
        this.category = category;
        this.location = location;
        this.description = description;
        this.priority = priority;
        this.imagePath = (imagePath == null) ? "" : imagePath;
        this.status = PENDING;
        this.adminRemarks = "";
        this.submissionDate = now();
        addHistory("Complaint submitted (Pending)");
    }

    private static String now() {
        return new SimpleDateFormat("dd-MM-yyyy HH:mm").format(new Date());
    }

    // ---------- Timeline ----------
    private void addHistory(String text) {
        if (history == null) history = new ArrayList<String>(); // purani files ke liye
        history.add(now() + "  -  " + text);
    }

    public String getTimeline() {
        if (history == null || history.isEmpty()) return "-";
        StringBuilder sb = new StringBuilder();
        for (String h : history) {
            sb.append("• ").append(h).append("\n");
        }
        return sb.toString();
    }

    // Restart ke baad counter wapas set karne ke liye
    public static void setCounter(int value) { counter = value; }
    public static int getCounter() { return counter; }

    // ---------- Status update (Overloading: 2 aur 3 parameters) ----------
    public void updateStatus(String newStatus, String remarks) {
        this.status = newStatus;
        if (remarks != null) {
            this.adminRemarks = remarks;
        }
        addHistory("Status changed to " + newStatus);
    }

    public void updateStatus(String newStatus, String remarks, String expected) {
        this.status = newStatus;
        if (remarks != null) {
            this.adminRemarks = remarks;
        }
        if (expected != null) {
            this.expectedDate = expected;
        }
        String entry = "Status: " + newStatus;
        if (remarks != null && !remarks.isEmpty()) entry += "  |  Reply: " + remarks;
        if (expected != null && !expected.isEmpty()) entry += "  |  Expected by: " + expected;
        addHistory(entry);
    }

    // ---------- Expected date aur Overdue ----------
    public static boolean isValidDate(String text) {
        try {
            SimpleDateFormat f = new SimpleDateFormat(DATE_FORMAT);
            f.setLenient(false);
            f.parse(text);
            return true;
        } catch (ParseException e) {
            return false;
        }
    }

    public String getExpectedDate() {
        return (expectedDate == null || expectedDate.isEmpty()) ? "-" : expectedDate;
    }

    /** Overdue: expected date guzar gayi aur complaint abhi tak Pending/In Progress hai. */
    public boolean isOverdue() {
        if (expectedDate == null || expectedDate.isEmpty()) return false;
        if (!(status.equals(PENDING) || status.equals(IN_PROGRESS))) return false;
        try {
            SimpleDateFormat f = new SimpleDateFormat(DATE_FORMAT);
            f.setLenient(false);
            Calendar end = Calendar.getInstance();
            end.setTime(f.parse(expectedDate));
            end.add(Calendar.DAY_OF_MONTH, 1); // expected din ke ant tak mohlat
            return new Date().after(end.getTime());
        } catch (ParseException e) {
            return false;
        }
    }

    public String getExpectedDisplay() {
        return isOverdue() ? getExpectedDate() + " (OVERDUE)" : getExpectedDate();
    }

    // ---------- Rating / Feedback ----------
    public boolean hasRating() { return rating > 0; }
    public int getRating() { return rating; }
    public String getFeedback() { return feedback == null ? "" : feedback; }

    public void submitFeedback(int stars, String comment) {
        this.rating = stars;
        this.feedback = comment;
        addHistory("Student rated " + stars + "/5");
    }

    public String getComplaintDetails() {
        String ratingText = hasRating()
                ? rating + " / 5" + (getFeedback().isEmpty() ? "" : "  -  " + getFeedback())
                : "Not rated yet";
        return "ID: " + complaintId + "\nStudent: " + studentName + " (" + studentUsername + ")"
                + "\nTitle: " + title + "\nCategory: " + category + "\nLocation: " + location
                + "\nPriority: " + priority + "\nStatus: " + status
                + "\nDate: " + submissionDate + "\nExpected Completion: " + getExpectedDisplay()
                + "\n\nDescription:\n" + description
                + "\n\nAdmin Reply:\n" + (adminRemarks == null || adminRemarks.isEmpty() ? "-" : adminRemarks)
                + "\n\nStudent Rating:\n" + ratingText
                + "\n\nTimeline:\n" + getTimeline();
    }

    public String getComplaintId() { return complaintId; }
    public String getStudentUsername() { return studentUsername; }
    public String getStudentName() { return studentName; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getSubmissionDate() { return submissionDate; }
    public String getAdminRemarks() { return adminRemarks; }
    public String getImagePath() { return imagePath; }
    public void setPriority(String priority) { this.priority = priority; }
}
