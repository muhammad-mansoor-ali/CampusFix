package campusfix.manager;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/** Object Serialization se data .dat files mein save/load karta hai. */
public class FileManager implements DataManager {

    public static final String DATA_DIR = "data";
    public static final String IMAGE_DIR = DATA_DIR + File.separator + "images";

    public FileManager() {
        new File(IMAGE_DIR).mkdirs(); // folders na hon to ban jayein
    }

    @Override
    public <T> void save(String fileName, ArrayList<T> list) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream(DATA_DIR + File.separator + fileName))) {
            out.writeObject(list);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> ArrayList<T> load(String fileName) throws IOException {
        File file = new File(DATA_DIR + File.separator + fileName);
        if (!file.exists()) {
            return new ArrayList<T>(); // first run: empty list
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (ArrayList<T>) in.readObject();
        } catch (ClassNotFoundException e) {
            throw new IOException("Data file corrupt hai: " + fileName);
        }
    }

    /** Report ko text file mein data/reports folder mein save karta hai. */
    public String saveReport(String text) throws IOException {
        File dir = new File(DATA_DIR, "reports");
        dir.mkdirs();
        String stamp = new java.text.SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date());
        File f = new File(dir, "CampusFix_Report_" + stamp + ".txt");
        try (Writer w = new OutputStreamWriter(new FileOutputStream(f), "UTF-8")) {
            w.write(text);
        }
        return f.getPath();
    }

    /** Complaint ki image ko data/images folder mein copy karta hai. */
    public String copyImage(File source) throws IOException {
        File dest = new File(IMAGE_DIR, System.currentTimeMillis() + "_" + source.getName());
        Files.copy(source.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
        return dest.getPath();
    }
}
