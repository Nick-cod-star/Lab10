
/**
 * This app represents an employee, extending the Person class.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/12/2026
 */
public class Employee extends Person {
    private int hireYear;
    private String idNum;

    /**
     * No-arg constructor default calling super() and initializing fields.
     */
    public Employee() {
        super();
        this.hireYear = 0;
        this.idNum = "Onboarding";
    }

    /**
     * Parameterized constructor to initialize name, hire year, and ID number.
     * @param name The name of the employee.
     * @param hireYear The year the employee was hired.
     * @param idNum The unique ID number.
     */
    public Employee(String name, int hireYear, String idNum) {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Calculating the employee's years of service.
     * @return The difference between CURRENT_YEAR and hireYear.
     */
    public int getServiceYears() {
        return CURRENT_YEAR - hireYear;
    }

    public int getHireYear() {
        return hireYear;
    }

    public void setHireYear(int hireYear) {
        this.hireYear = hireYear;
    }

    public String getIdNum() {
        return idNum;
    }

    public void setIdNum(String idNum) {
        this.idNum = idNum;
    }

    /**
     * Override equals method to compare Employee objects by idNum case-insensitively.
     */
    @Override
    public boolean equals(Object o) {
        boolean isEqual = false;
        if (o != null && getClass() == o.getClass()) {
            Employee copy = (Employee) o;
            if (idNum.equalsIgnoreCase(copy.idNum)) {
                isEqual = true;
            }
        }
        return isEqual;
    }

    /**
     * Formats employee information using super.toString().
     */
    @Override
    public String toString() {
        return super.toString() + "\n" +
               "ID Number: " + idNum + "\n" +
               "Year Hired: " + hireYear + ", Years Of Service: " + getServiceYears();
    }
}