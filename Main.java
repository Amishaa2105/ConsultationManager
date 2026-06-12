import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        Scanner scanner = new Scanner(System.in);
        int counter = 1; 

        System.out.println("=== Humara Pandit Consultation Manager ===");

        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Log New Consultation");
            System.out.println("2. View All Consultations");
            System.out.println("3. Search by Astrologer");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                System.out.print("Enter Astrologer Name: ");
                String astName = scanner.nextLine();
                System.out.print("Enter Customer Name: ");
                String custName = scanner.nextLine();
                System.out.print("Enter Date & Time (e.g., 12-06-2026 10:00 AM): ");
                String dt = scanner.nextLine();
                System.out.print("Enter Consultation Summary/Notes: ");
                String notes = scanner.nextLine();

                String uniqueId = "REC" + counter++;
                Consultation newRecord = new Consultation(uniqueId, astName, custName, dt, notes);
                manager.addConsultation(newRecord);

            } else if (choice.equals("2")) {
                manager.displayAll();

            } else if (choice.equals("3")) {
                System.out.print("Enter Astrologer Name to search: ");
                String searchName = scanner.nextLine();
                manager.searchByAstrologer(searchName);

            } else if (choice.equals("4")) {
                System.out.println("Exiting application. Goodbye!");
                break;
            } else {
                System.out.println("❌ Invalid choice! Please enter a number between 1 and 4.");
            }
        }
        scanner.close();
    }
}