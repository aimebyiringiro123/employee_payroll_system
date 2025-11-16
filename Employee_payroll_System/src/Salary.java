import java.util.*;

public class Salary extends Deduction {
    protected double basicSalary;
    protected double grossSalary;
    protected double netSalary;

    public Salary(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter basic salary (>0): ");
        basicSalary = sc.nextDouble();

        System.out.print("Enter gross salary (>0): ");
        grossSalary = sc.nextDouble();

        System.out.print("Enter net salary (>0): ");
        netSalary = sc.nextDouble();
        sc.nextLine();

        if (basicSalary <= 0 || grossSalary <= 0 || netSalary <= 0) {
            throw new PayrollException("Salary values must be >0.");
        }
    }
}
