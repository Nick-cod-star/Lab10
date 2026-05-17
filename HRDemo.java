
/**
 * Driver class to demonstrate polymorphism and test inheritance structure.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/12/20206
 */
public class HRDemo {
    public static void main(String[] args) {
        // Create FullTime object fred
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);

        // Create Adjunct object barney
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);

        // Create default FullTime object wilma
        FullTime wilma = new FullTime();

        // Update wilma using setters
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        // Create Employee object betty
        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");

        // Create FullTime object wilma2
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        // Create staff array using the Employee superclass type
        Employee[] staff = { fred, barney, wilma, betty, wilma2 };

        // Print out each of the staff objects
        printStaff(staff);

        // Use equals() to check if wilma and wilma2 match by idNum
        boolean samePerson = wilma.equals(wilma2);
        System.out.println("wilma and wilma2 are the same person: " + samePerson);
        System.out.println();

        // Update wilma object name to "Slate, Wilma" after comparison match confirmed
        if (samePerson) {
            wilma.setName("Slate, Wilma");
        }

        // Create and initialize staff2 array without wilma2
        Employee[] staff2 = { fred, barney, wilma, betty };

        // Repeat print operation for staff2
        printStaff(staff2);
    }

    /**
     * Helper method to handle printing staff arrays uniformly with index headers.
     */
    private static void printStaff(Employee[] staffArray) {
        int index = 1;
        for (Employee emp : staffArray) {
            System.out.println("Employee" + index);
            System.out.println(emp);
            System.out.println();
            index++;
        }
    }
}