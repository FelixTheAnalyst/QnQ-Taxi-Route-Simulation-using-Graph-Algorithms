package part_two;

/**
 * Represents a company that owns shops and taxis.
 */

public class Company {
    public String name;

    /**
     * Constructor for Company. 
     * 
     * @param name The name of the company. 
     */
    public Company(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Company: " + name;
    }
}
