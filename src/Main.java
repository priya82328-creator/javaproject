/**
 * Simple data holder for one patient's details.
 */
public class Main {
    public String id, name, age, gender, phone, blood, address, disease;

    public Main(String id, String name, String age, String gender,
                   String phone, String blood, String address, String disease) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.blood = blood;
        this.address = address;
        this.disease = disease;
    }

    // Turn patient into one line of text for saving to file
    public String toLine() {
        return String.join("|",
                id, name, age, gender, phone, blood,
                address.replace("\n", " "), disease.replace("\n", " "));
    }

    // Rebuild a patient from a saved line of text
    public static Main fromLine(String line) {
        String[] p = line.split("\\|", -1);
        if (p.length != 8) return null;
        return new Main(p[0], p[1], p[2], p[3], p[4], p[5], p[6], p[7]);
    }
}