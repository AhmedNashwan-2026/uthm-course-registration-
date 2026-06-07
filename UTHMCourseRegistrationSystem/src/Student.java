// Student.java
// This child class inherits from the Person superclass.
// It inherits name and email from Person and adds student-specific attributes.
public class Student extends Person {
    // Attributes / data fields
    private String studentId;
    private String program;
    private int semester;

    // Constructor to initialize Student object
    public Student(String studentId, String name, String email, String program, int semester) {
        // Use super to call the parent class (Person) constructor
        super(name, email);
        this.studentId = studentId;
        this.program = program;
        this.semester = semester;
    }

    // Accessors / getters
    public String getStudentId() {
        return this.studentId;
    }

    public String getProgram() {
        return this.program;
    }

    public int getSemester() {
        return this.semester;
    }

    // Mutators / setters
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    // Overriding the displayInfo method from the parent class
    public void displayInfo() {
        // Call the parent method to display name and email
        super.displayInfo();
        System.out.println("Student ID: " + this.studentId);
        System.out.println("Program: " + this.program);
        System.out.println("Semester: " + this.semester);
    }

    // Method to return a string representation of the student
    public String toString() {
        return "ID: " + this.studentId + ", Name: " + this.getName() + ", Program: " + this.program + ", Semester: " + this.semester;
    }
}
