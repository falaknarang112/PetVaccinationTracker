
package petVaccination2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Comparator;
import java.util.Scanner;

import java.util.stream.Collectors;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== PET VACCINATION TRACKER =====");
            System.out.println("1. Register Owner");
            System.out.println("2. Add Pet");
            System.out.println("3. View Owners");
            System.out.println("4. View Pets");
            System.out.println("5. View Vaccine Catalogue");
            System.out.println("6. Add Vaccine");
            System.out.println("7. Record Vaccination");
            System.out.println("8. View Pet History");
            System.out.println("9. Upcoming Vaccinations");
            System.out.println("10. Overdue Vaccinations");
            System.out.println("11. Monthly Report");
            System.out.println("12. Exit");

            int choice = readInt("Enter choice: ");

            try {

                switch (choice) {

                    case 1:
                        registerOwner();
                        break;

                    case 2:
                        addPet();
                        break;

                    case 3:
                        viewOwners();
                        break;

                    case 4:
                        viewPets();
                        break;

                    case 5:
                        viewVaccines();
                        break;

                    case 6:
                        addVaccine();
                        break;

                    case 7:
                        recordVaccination();
                        break;

                    case 8:
                        petHistory();
                        break;

                    case 9:
                        showUpcoming();
                        break;

                    case 10:
                        showOverdue();
                        break;

                    case 11:
                        monthlyReport();
                        break;

                    case 12:
                        System.out.println("Application closed.");
                        return;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    // Read integer input
    static int readInt(String message) {

        System.out.print(message);
        return Integer.parseInt(sc.nextLine());
    }

    // 1. Register Owner
    static void registerOwner() throws SQLException {

        System.out.print("Owner name: ");
        String name = sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        String sql =
            "INSERT INTO owners(name, phone, email) VALUES(?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, phone);
            ps.setString(3, email);

            ps.executeUpdate();

            System.out.println("Owner registered successfully.");
        }
    }

    // 2. Add Pet
    static void addPet() throws SQLException {

        System.out.print("Pet name: ");
        String name = sc.nextLine();

        System.out.print("Species: ");
        String species = sc.nextLine();

        int age = readInt("Age: ");
        int ownerId = readInt("Owner ID: ");

        String sql =
            "INSERT INTO pets(name, species, age, ownerId) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, species);
            ps.setInt(3, age);
            ps.setInt(4, ownerId);

            ps.executeUpdate();

            System.out.println("Pet added successfully.");
        }
    }

    // 3. View Owners using ArrayList
    static void viewOwners() throws SQLException {

        ArrayList<Owner> owners = new ArrayList<>();

        String sql = "SELECT * FROM owners";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                owners.add(new Owner(
                    rs.getInt("ownerId"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email")
                ));
            }
        }

        if (owners.isEmpty()) {
            System.out.println("No owners found.");
        } else {
            owners.forEach(o -> o.display());
        }
    }

    // 4. View Pets using ArrayList
    static void viewPets() throws SQLException {

        ArrayList<Pet> pets = new ArrayList<>();

        String sql = "SELECT * FROM pets";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                pets.add(new Pet(
                    rs.getInt("petId"),
                    rs.getString("name"),
                    rs.getString("species"),
                    rs.getInt("age"),
                    rs.getInt("ownerId")
                ));
            }
        }

        if (pets.isEmpty()) {
            System.out.println("No pets found.");
        } else {
            pets.forEach(p -> p.display());
        }
    }

    // 5. View Vaccine Catalogue using HashMap
    static void viewVaccines() throws SQLException {

        HashMap<Integer, Vaccine> vaccines = new HashMap<>();

        String sql = "SELECT * FROM vaccines";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Vaccine v = new Vaccine(
                    rs.getInt("vaccineId"),
                    rs.getString("vaccineName"),
                    rs.getInt("intervalDays")
                );

                // Use getter instead of directly accessing private field
                vaccines.put(v.getVaccineId(), v);
            }
        }

        if (vaccines.isEmpty()) {
            System.out.println("No vaccines found.");
        } else {
            vaccines.values().forEach(v -> v.display());
        }
    }

    // 6. Add Vaccine
    static void addVaccine() throws SQLException {

        System.out.print("Vaccine name: ");
        String name = sc.nextLine();

        int days = readInt("Repeat interval in days: ");

        if (days <= 0) {
            System.out.println("Enter a positive interval.");
            return;
        }

        String sql =
            "INSERT INTO vaccines(vaccineName, intervalDays) VALUES(?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, days);

            ps.executeUpdate();

            System.out.println("Vaccine added successfully.");
        }
    }

    // 7. Record Vaccination
    static void recordVaccination() throws SQLException {

        int petId = readInt("Pet ID: ");
        int vaccineId = readInt("Vaccine ID: ");

        System.out.print("Vaccination date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        int interval;

        String sql =
            "SELECT intervalDays FROM vaccines WHERE vaccineId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, vaccineId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    System.out.println("Vaccine not found.");
                    return;
                }

                interval = rs.getInt("intervalDays");
            }
        }

        // Calculate next due date
        LocalDate nextDue = date.plusDays(interval);

        String insert =
            "INSERT INTO vaccination_records " +
            "(petId, vaccineId, vaccinationDate, nextDueDate) " +
            "VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(insert)) {

            ps.setInt(1, petId);
            ps.setInt(2, vaccineId);
            ps.setDate(3, Date.valueOf(date));
            ps.setDate(4, Date.valueOf(nextDue));

            ps.executeUpdate();

            System.out.println("Vaccination recorded successfully.");
            System.out.println("Next due date: " + nextDue);
        }
    }

    // Get all vaccination records
    static ArrayList<VaccinationRecord> getRecords()
            throws SQLException {

        ArrayList<VaccinationRecord> records = new ArrayList<>();

        String sql =
            "SELECT r.recordId, p.petId, p.name AS petName, " +
            "v.vaccineName, r.vaccinationDate, r.nextDueDate " +
            "FROM vaccination_records r " +
            "JOIN pets p ON r.petId=p.petId " +
            "JOIN vaccines v ON r.vaccineId=v.vaccineId";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                records.add(new VaccinationRecord(
                    rs.getInt("recordId"),
                    rs.getInt("petId"),
                    rs.getString("petName"),
                    rs.getString("vaccineName"),
                    rs.getDate("vaccinationDate").toLocalDate(),
                    rs.getDate("nextDueDate").toLocalDate()
                ));
            }
        }

        return records;
    }

    // 8. Pet-wise Vaccination History
    static void petHistory() throws SQLException {

        int petId = readInt("Enter Pet ID: ");

        List<VaccinationRecord> history =
            getRecords().stream()
                .filter(r -> r.petId == petId)
                .collect(Collectors.toList());

        if (history.isEmpty()) {
            System.out.println("No vaccination history found.");
        } else {
            history.forEach(r -> r.display());
        }
    }

    // 9. Upcoming Vaccinations
    static void showUpcoming() throws SQLException {

        LocalDate today = LocalDate.now();

        List<VaccinationRecord> upcoming =
            getRecords().stream()
                .filter(r ->
                    !r.nextDueDate.isBefore(today) &&
                    !r.nextDueDate.isAfter(today.plusDays(30))
                )
                .sorted(Comparator.comparing(r -> r.nextDueDate))
                .collect(Collectors.toList());

        System.out.println("Upcoming Vaccinations:");

        if (upcoming.isEmpty()) {
            System.out.println("No upcoming vaccinations.");
        } else {
            upcoming.forEach(r -> r.display());
        }
    }

    // 10. Overdue Vaccinations
    static void showOverdue() throws SQLException {

        LocalDate today = LocalDate.now();

        List<VaccinationRecord> overdue =
            getRecords().stream()
                .filter(r -> r.nextDueDate.isBefore(today))
                .sorted(Comparator.comparing(r -> r.nextDueDate))
                .collect(Collectors.toList());

        System.out.println("Overdue Vaccinations:");

        if (overdue.isEmpty()) {
            System.out.println("No overdue vaccinations.");
        } else {
            overdue.forEach(r -> r.display());
        }
    }

    // 11. Monthly Report
    static void monthlyReport() throws SQLException {

        int year = readInt("Enter year: ");
        int month = readInt("Enter month (1-12): ");

        if (month < 1 || month > 12) {
            System.out.println("Invalid month.");
            return;
        }

        List<VaccinationRecord> report =
            getRecords().stream()
                .filter(r ->
                    r.nextDueDate.getYear() == year &&
                    r.nextDueDate.getMonthValue() == month
                )
                .sorted(Comparator.comparing(r -> r.nextDueDate))
                .collect(Collectors.toList());

        System.out.println("Monthly Vaccination Report:");

        if (report.isEmpty()) {
            System.out.println("No vaccinations due this month.");
        } else {
            report.forEach(r -> r.display());
        }
    }
}
