import java.util.*;

public class Allowance extends Attendance {
    private double housingAllowance;
    private double transportAllowance;

    public Allowance(Scanner sc) throws PayrollException {
        super(sc);

        System.out.print("Enter housing allowance (>=0): ");
        housingAllowance = sc.nextDouble();

        System.out.print("Enter transport allowance (>=0): ");
        transportAllowance = sc.nextDouble();
        sc.nextLine();

        if (housingAllowance < 0 || transportAllowance < 0) {
            throw new PayrollException("Allowance values must be >= 0.");
        }
    }

    public double getTotalAllowance() {
        return housingAllowance + transportAllowance;
    }
}
