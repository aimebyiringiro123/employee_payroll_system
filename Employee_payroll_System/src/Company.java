import java.util.*;

public class Company extends Entity {
    private String companyName;
    private String address;
    private String phoneNumber;
    private String email;

    public Company(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter company name: ");
        companyName = sc.nextLine();

        System.out.print("Enter address: ");
        address = sc.nextLine();

        System.out.print("Enter phone number (10 digits): ");
        phoneNumber = sc.nextLine();

        if (!phoneNumber.matches("\\d{10}")) {
            throw new PayrollException("Phone must be exactly 10 digits.");
        }

        System.out.print("Enter email: ");
        email = sc.nextLine();

        if (!email.contains("@") || !email.contains(".")) {
            throw new PayrollException("Invalid email format.");
        }
    }
}
