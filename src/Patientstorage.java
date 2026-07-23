import java.io.*;
import java.util.*;

/**
 * Handles saving and loading patients to/from "patients.txt".
 */
public class Patientstorage {
    private static final String FILE_NAME = "patients.txt";

    public static List<Main> load() {
        List<Main> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) return list;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) continue;
                Main p = Main.fromLine(line);
                if (p != null) list.add(p);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void save(List<Main> patients) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Main p : patients) {
                writer.write(p.toLine());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}