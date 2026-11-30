package petVaccination2;



public class Owner {

    int ownerId;
    String name;
    String phone;
    String email;

    public Owner(int ownerId, String name, String phone, String email) {
        this.ownerId = ownerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public void display() {
        System.out.println("Owner ID: " + ownerId);
        System.out.println("Owner Name: " + name);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
    }
}