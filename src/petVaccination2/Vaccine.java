package petVaccination2;




public class Vaccine {

    private int vaccineId;
    String vaccineName;
    int intervalDays;

    // Constructor
    public Vaccine(int vaccineId, String vaccineName, int intervalDays) {
        this.vaccineId = vaccineId;
        this.vaccineName = vaccineName;
        this.intervalDays = intervalDays;
    }

    // Getter for vaccineId
    public int getVaccineId() {
        return vaccineId;
    }

    // Display vaccine details
    public void display() {
        System.out.println("Vaccine ID: " + vaccineId);
        System.out.println("Vaccine Name: " + vaccineName);
        System.out.println("Recommended Interval: " + intervalDays + " days");
    }
}
