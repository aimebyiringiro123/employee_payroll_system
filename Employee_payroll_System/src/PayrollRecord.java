import java.util.Scanner;

public class PayrollRecord extends Salary {

    public PayrollRecord(Scanner sc) throws PayrollException {
        super(sc);
    }

    public double calculateNetSalary() {
        return basicSalary + getTotalAllowance() - getTotalDeduction();
    }
}
