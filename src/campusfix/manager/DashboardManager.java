package campusfix.manager;

import campusfix.model.Complaint;
import java.util.ArrayList;

/** Dashboard ki statistics calculate karta hai (loops + conditions). */
public class DashboardManager {

    public static int countByStatus(ArrayList<Complaint> list, String status) {
        int count = 0;
        for (Complaint c : list) {
            if (c.getStatus().equals(status)) count++;
        }
        return count;
    }

    public static int countByPriority(ArrayList<Complaint> list, String priority) {
        int count = 0;
        for (Complaint c : list) {
            if (c.getPriority().equals(priority)) count++;
        }
        return count;
    }

    public static int countByCategory(ArrayList<Complaint> list, String category) {
        int count = 0;
        for (Complaint c : list) {
            if (c.getCategory().equals(category)) count++;
        }
        return count;
    }

    public static int countOverdue(ArrayList<Complaint> list) {
        int count = 0;
        for (Complaint c : list) {
            if (c.isOverdue()) count++;
        }
        return count;
    }

    /** Printable text report (file mein export hoti hai). */
    public static String buildReport(ArrayList<Complaint> list, int students, double avgRating,
                                     String[] statuses, String[] categories) {
        StringBuilder sb = new StringBuilder();
        sb.append("==============================================\n");
        sb.append("        CAMPUSFIX - COMPLAINT REPORT\n");
        sb.append("==============================================\n");
        sb.append("Generated: ").append(new java.text.SimpleDateFormat("dd-MM-yyyy HH:mm").format(new java.util.Date())).append("\n\n");
        sb.append("Total Students   : ").append(students).append("\n");
        sb.append("Total Complaints : ").append(list.size()).append("\n");
        sb.append("Overdue          : ").append(countOverdue(list)).append("\n");
        sb.append("Average Rating   : ").append(avgRating == 0 ? "No ratings yet" : String.format("%.1f / 5", avgRating)).append("\n\n");
        sb.append("--- By Status ---\n");
        for (String st : statuses) {
            sb.append(String.format("%-15s : %d%n", st, countByStatus(list, st)));
        }
        sb.append("\n--- By Category ---\n");
        for (String cat : categories) {
            sb.append(String.format("%-25s : %d%n", cat, countByCategory(list, cat)));
        }
        sb.append("\n--- By Priority ---\n");
        for (String p : new String[]{"High", "Medium", "Low"}) {
            sb.append(String.format("%-15s : %d%n", p, countByPriority(list, p)));
        }
        sb.append("\n--- All Complaints ---\n");
        for (Complaint c : list) {
            sb.append(String.format("%s | %s | %s | %s | %s | Expected: %s%n", c.getComplaintId(),
                    c.getStudentName(), c.getTitle(), c.getPriority(), c.getStatus(), c.getExpectedDisplay()));
        }
        return sb.toString();
    }
}
