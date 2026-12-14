package campusfix.manager;

import java.io.IOException;
import java.util.ArrayList;

/** Interface: save/load ka common contract. FileManager isko implement karta hai. */
public interface DataManager {
    <T> void save(String fileName, ArrayList<T> list) throws IOException;
    <T> ArrayList<T> load(String fileName) throws IOException;
}
