import java.util.*;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(Scanner sc) throws PayrollException {
        System.out.print("Enter ID (>0): ");
        id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) {
            throw new PayrollException("ID must be greater than 0.");
        }

        System.out.print("Enter created date: ");
        createdDate = sc.nextLine();

        System.out.print("Enter updated date: ");
        updatedDate = sc.nextLine();

        if (createdDate.isEmpty() || updatedDate.isEmpty()) {
            throw new PayrollException("Dates cannot be empty.");
        }
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}
