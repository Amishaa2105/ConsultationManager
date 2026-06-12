public class Consultation {
    private String id;
    private String astrologerName;
    private String customerName;
    private String dateTime;
    private String notes;

    public Consultation(String id, String astrologerName, String customerName, String dateTime, String notes) {
        this.id = id;
        this.astrologerName = astrologerName;
        this.customerName = customerName;
        this.dateTime = dateTime;
        this.notes = notes;
    }

    public String getId() { return id; }
    public String getAstrologerName() { return astrologerName; }
    public String getCustomerName() { return customerName; }
    public String getDateTime() { return dateTime; }
    public String getNotes() { return notes; }

    public void displayDetails() {
        System.out.println("\n------------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Astrologer: " + astrologerName);
        System.out.println("Customer: " + customerName);
        System.out.println("Date/Time: " + dateTime);
        System.out.println("Notes: " + notes);
        System.out.println("------------------------------------");
    }
}