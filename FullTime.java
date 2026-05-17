
/**
 * This Java application represents a full-time employee with an annual salary.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/12/2026 
 */
public class FullTime extends Employee {
    private double salary;

    /**
     * Default constructor.
     */
    public FullTime() {
        super();
        this.salary = 0.0;
    }

    /**
     * The constructor parameterized for FullTime employee.
     */
    public FullTime(String name, int hireYear, String idNum, double salary) {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    /**
     * Formating the full-time employee data with salary formatted as currency.
     */
    @Override
    public String toString() {
        return super.toString() + "\n" +
               String.format("Salary: $%,.2f", salary);
    }
}