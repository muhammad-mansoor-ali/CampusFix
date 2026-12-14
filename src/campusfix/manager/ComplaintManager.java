package campusfix.manager;

import campusfix.model.Complaint;
import java.io.IOException;
import java.util.ArrayList;

/** Complaints add, update, search, filter aur cancel karta hai. */
public class ComplaintManager {

    private static final String FILE = "complaints.dat";
    private ArrayList<Complaint> complaints;
    private FileManager fileManager;

    public ComplaintManager(FileManager fileManager) {
        this.fileManager = fileManager;
        try {
            complaints = fileManager.load(FILE);
        } catch (IOException e) {
            System.out.println("Complaints load error: " + e.getMessage());
            complaints = new ArrayList<Complaint>();
        }
        // Restart ke baad duplicate ID na bane: sab se bara number dhoondo
        int max = 1000;
        for (Complaint c : complaints) {
            int n = Integer.parseInt(c.getComplaintId().substring(3));
            if (n > max) max = n;
        }
        Complaint.setCounter(max);
    }

    private void save() {
        try {
            fileManager.save(FILE, complaints);
        } catch (IOException e) {
            System.out.println("Complaints save error: " + e.getMessage());
        }
    }

    public void addComplaint(Complaint c) {
        complaints.add(c);
        save();
    }

    public void updateStatus(String id, String status, String remarks, String expectedDate) {
        Complaint c = searchComplaint(id);
        if (c != null) {
            c.updateStatus(status, remarks, expectedDate);
            save();
        }
    }

    /** Student sirf apni Pending complaint cancel kar sakta hai. */
    public void cancelComplaint(String id, String username) throws Exception {
        Complaint c = searchComplaint(id);
        if (c == null) throw new Exception("Complaint nahi mili.");
        if (!c.getStudentUsername().equals(username)) throw new Exception("Access denied: ye aapki complaint nahi hai.");
        if (!c.getStatus().equals(Complaint.PENDING)) throw new Exception("Sirf Pending complaint cancel ho sakti hai.");
        c.updateStatus(Complaint.CANCELLED, null);
        save();
    }

    /** Student sirf apni Resolved complaint ko, sirf ek baar rate kar sakta hai. */
    public void submitFeedback(String id, String username, int stars, String comment) throws Exception {
        Complaint c = searchComplaint(id);
        if (c == null) throw new Exception("Complaint nahi mili.");
        if (!c.getStudentUsername().equals(username)) throw new Exception("Access denied: ye aapki complaint nahi hai.");
        if (!c.getStatus().equals(Complaint.RESOLVED)) throw new Exception("Rating sirf Resolved complaint par de sakte hain.");
        if (c.hasRating()) throw new Exception("Is complaint ko aap pehle hi rate kar chuke hain.");
        if (stars < 1 || stars > 5) throw new Exception("Rating 1 se 5 ke beech honi chahiye.");
        c.submitFeedback(stars, comment);
        save();
    }

    public double getAverageRating() {
        int sum = 0, n = 0;
        for (Complaint c : complaints) {
            if (c.hasRating()) { sum += c.getRating(); n++; }
        }
        return n == 0 ? 0 : (double) sum / n;
    }

    public ArrayList<Complaint> getOverdue() {
        ArrayList<Complaint> list = new ArrayList<Complaint>();
        for (Complaint c : complaints) {
            if (c.isOverdue()) list.add(c);
        }
        return list;
    }

    // Method OVERLOADING: same naam, different parameters
    public Complaint searchComplaint(String id) {
        for (Complaint c : complaints) {
            if (c.getComplaintId().equalsIgnoreCase(id)) return c;
        }
        return null;
    }

    public Complaint searchComplaint(String id, String status) {
        Complaint c = searchComplaint(id);
        if (c != null && c.getStatus().equals(status)) return c;
        return null;
    }

    public ArrayList<Complaint> getAll() { return complaints; }

    public ArrayList<Complaint> getByStudent(String username) {
        ArrayList<Complaint> list = new ArrayList<Complaint>();
        for (Complaint c : complaints) {
            if (c.getStudentUsername().equals(username)) list.add(c);
        }
        return list;
    }

    /** "All" ka matlab filter nahi lagana. keyword: ID, title, ya student name mein dhoondta hai. */
    public ArrayList<Complaint> filter(String keyword, String status, String category, String priority) {
        ArrayList<Complaint> list = new ArrayList<Complaint>();
        String k = keyword.trim().toLowerCase();
        for (Complaint c : complaints) {
            boolean okKey = k.isEmpty() || c.getComplaintId().toLowerCase().contains(k)
                    || c.getTitle().toLowerCase().contains(k)
                    || c.getStudentName().toLowerCase().contains(k);
            boolean okStatus = status.equals("All") || c.getStatus().equals(status);
            boolean okCat = category.equals("All") || c.getCategory().equals(category);
            boolean okPri = priority.equals("All") || c.getPriority().equals(priority);
            if (okKey && okStatus && okCat && okPri) list.add(c);
        }
        return list;
    }
}
