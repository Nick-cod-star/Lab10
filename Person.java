
/**
 * This java application represents the basic person with a name.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/12/2026
 */
public class Person {
    private String name;
    public static final int CURRENT_YEAR = 2025; 

    /**
     * The default constructor sets the name to "No name yet".
     */
    public Person() {
        this.name = "No name yet";
    }

    /**
     * Constructor accepts a specific name.
     * @param name The name of the person.
     */
    public Person(String name) {
        this.name = name;
    }

    /**
     * Sets the name of the person.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the name of the person.
     * @return The current name.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Formats the person's information as a String.
     * @return Formatted string with the name.
     */
    @Override
    public String toString() {
        return "Name: " + name;
    }
}