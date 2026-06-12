import java.util.ArrayList;

public class Manager {
    private ArrayList<Consultation> records = new ArrayList<>();

    public void addConsultation(Consultation c) {
        records.add(c);
        System.out.println("✅ Record saved successfully!");
    }

    public void displayAll() {
        if (records.isEmpty()) {
            System.out.println("⚠️ No records found.");
            return;
        }
        for (Consultation c : records) {
            c.displayDetails();
        }
    }

    public void searchByAstrologer(String name) {
        boolean found = false;
        for (Consultation c : records) {
            if (c.getAstrologerName().equalsIgnoreCase(name)) {
                c.displayDetails();
                found = true;
            }
        }
        if (!found) {
            System.out.println("❌ No records found for Astrologer: " + name);
        }
    }
}