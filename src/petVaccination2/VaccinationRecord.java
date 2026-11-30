
package petVaccination2;

import java.time.LocalDate;

public class VaccinationRecord {

    int recordId;
    int petId;
    String petName;
    String vaccineName;
    LocalDate vaccinationDate;
    LocalDate nextDueDate;

    // Constructor
    public VaccinationRecord(int recordId, int petId,
            String petName, String vaccineName,
            LocalDate vaccinationDate, LocalDate nextDueDate) {

        this.recordId = recordId;
        this.petId = petId;
        this.petName = petName;
        this.vaccineName = vaccineName;
        this.vaccinationDate = vaccinationDate;
        this.nextDueDate = nextDueDate;
    }

    // Display vaccination details
    public void display() {

        System.out.println("----------------------------");
        System.out.println("Record ID: " + recordId);
        System.out.println("Pet ID: " + petId);
        System.out.println("Pet Name: " + petName);
        System.out.println("Vaccine Name: " + vaccineName);
        System.out.println("Vaccination Date: " + vaccinationDate);
        System.out.println("Next Due Date: " + nextDueDate);
        System.out.println("----------------------------");
    }
}
