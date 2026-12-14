package campusfix.manager;

/** Poori application mein shared managers (ek hi jagah se access). */
public class AppContext {
    public static final FileManager files = new FileManager();
    public static final UserManager users = new UserManager(files);
    public static final ComplaintManager complaints = new ComplaintManager(files);
}
