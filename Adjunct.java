
/**
 * This java class represents an adjunct instructor paid by hours 
 * and hourly rate.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/12/2026
 */
public class Adjunct extends Employee {
    private double hours;
    private double hrRate;

    /**
     * Default constructor.
     */
    public Adjunct() {
        super();
        this.hours = 0.0;
        this.hrRate = 0.0;
    }

    /**
     * Parameterized constructor for Adjunct employee.
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    public double getHours() {
        return hours;
    }

    public void setHours(double hours) {
        this.hours = hours;
    }

    public double getHrRate() {
        return hrRate;
    }

    public void setHrRate(double hrRate) {
        this.hrRate = hrRate;
    }

    /**
     * Calculates salary based on hours worked multiplied by hourly rate.
     */
    public double getSalary() {
        return hours * hrRate;
    }

    /**
     * Formats the adjunct employee data with hourly rates and total salary as currency.
     */
    @Override
    public String toString() {
        return super.toString() + "\n" +
               "Hours: " + hours + ", Hourly Rate: " + hrRate + ", " +
               String.format("Salary: $%,.2f", getSalary());
    }
}