// Person.java
// This is a superclass that stores common information like name and email.
public class Person {
    // Attributes / data fields
    private String name;
    private String email;

    // Constructor to initialize Person object
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Accessors / getters
    public String getName() {
        return this.name;
    }

    public String getEmail() {
        return this.email;
    }

    // Mutators / setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Method to display person information
    public void displayInfo() {
        System.out.println("Name: " + this.name);
        System.out.println("Email: " + this.email);
    }
}
