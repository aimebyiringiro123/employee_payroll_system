import java.util.*;

public class Department extends Company {
    private String departmentName;
    private String departmentCode;

    public Department(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter department name: ");
        departmentName = sc.nextLine();

        System.out.print("Enter department code (alphanumeric, ≥3 chars): ");
        departmentCode = sc.nextLine();

        if (!departmentCode.matches("[A-Za-z0-9]{3,}")) {
            throw new PayrollException("Department code must be alphanumeric & ≥3 characters.");
        }
    }
}
