import java.util.*;

public class Deduction extends Allowance {
    private double taxDeduction;
    private double loanDeduction;

    public Deduction(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter tax deduction (>=0): ");
        taxDeduction = sc.nextDouble();

        System.out.print("Enter loan deduction (>=0): ");
        loanDeduction = sc.nextDouble();
        sc.nextLine();

        if (taxDeduction < 0 || loanDeduction < 0) {
            throw new PayrollException("Deductions must be >= 0.");
        }
    }

    public double getTotalDeduction() {
        return taxDeduction + loanDeduction;
    }
}
