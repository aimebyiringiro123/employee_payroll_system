import java.util.*;

public class Employee extends Manager {
    private String employeeName;
    private int employeeId;
    private String designation;
    private String contactNumber;

    public Employee(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter employee name: ");
        employeeName = sc.nextLine();

        System.out.print("Enter employee ID (>0): ");
        employeeId = sc.nextInt();
        sc.nextLine();

        if (employeeId <= 0) {
            throw new PayrollException("Employee ID must be >0.");
        }

        System.out.print("Enter designation: ");
        designation = sc.nextLine();

        System.out.print("Enter contact number (10 digits): ");
        contactNumber = sc.nextLine();

        if (!contactNumber.matches("\\d{10}")) {
            throw new PayrollException("Contact number must be 10 digits.");
        }
    }
}
