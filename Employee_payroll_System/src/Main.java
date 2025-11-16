import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            PayrollRecord payroll = new PayrollRecord(sc);

            System.out.println("\n=== FINAL NET SALARY ===");
            System.out.println("Net Salary = " + payroll.calculateNetSalary());

        } catch (PayrollException e) {
            System.out.println("ERROR: " + e.getMessage());
        }

        sc.close();
    }
}
