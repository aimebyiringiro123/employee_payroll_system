import java.util.*;

public class Attendance extends Employee {
    private int totalDays;
    private int presentDays;
    private int leaveDays;

    public Attendance(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter total days (>=0): ");
        totalDays = sc.nextInt();

        System.out.print("Enter present days (>=0): ");
        presentDays = sc.nextInt();

        System.out.print("Enter leave days (>=0): ");
        leaveDays = sc.nextInt();
        sc.nextLine();

        if (totalDays < 0 || presentDays < 0 || leaveDays < 0) {
            throw new PayrollException("Days cannot be negative.");
        }

        if (presentDays > totalDays) {
            throw new PayrollException("Present days cannot exceed total days.");
        }
    }
}
