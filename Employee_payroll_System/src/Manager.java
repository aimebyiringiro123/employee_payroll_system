import java.util.*;

public class Manager extends Department {
    private String managerName;
    private String managerEmail;
    private String phone;

    public Manager(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter manager name: ");
        managerName = sc.nextLine();

        if (managerName.isEmpty()) {
            throw new PayrollException("Manager name cannot be empty.");
        }

        System.out.print("Enter manager email: ");
        managerEmail = sc.nextLine();

        if (!managerEmail.contains("@") || !managerEmail.contains(".")) {
            throw new PayrollException("Invalid manager email.");
        }

        System.out.print("Enter phone number (10 digits): ");
        phone = sc.nextLine();

        if (!phone.matches("\\d{10}")) {
            throw new PayrollException("Phone must be 10 digits.");
        }
    }
}
