// Course.java
// This class represents a course in UTHM.
public class Course {
    // Attributes / data fields
    private String courseCode;
    private String courseName;
    private int creditHour;
    private int maxSeats;

    // Constructor to initialize Course object
    public Course(String courseCode, String courseName, int creditHour, int maxSeats) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.creditHour = creditHour;
        this.maxSeats = maxSeats;
    }

    // Accessors / getters
    public String getCourseCode() {
        return this.courseCode;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public int getCreditHour() {
        return this.creditHour;
    }

    public int getMaxSeats() {
        return this.maxSeats;
    }

    // Mutators / setters
    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public void setCreditHour(int creditHour) {
        this.creditHour = creditHour;
    }

    public void setMaxSeats(int maxSeats) {
        this.maxSeats = maxSeats;
    }

    // Method to display course information
    public void displayInfo() {
        System.out.println("Course Code: " + this.courseCode);
        System.out.println("Course Name: " + this.courseName);
        System.out.println("Credit Hour: " + this.creditHour);
        System.out.println("Max Seats: " + this.maxSeats);
    }

    // Method to return a string representation of the course
    public String toString() {
        return "Code: " + this.courseCode + ", Name: " + this.courseName + ", Credits: " + this.creditHour + ", Max Seats: " + this.maxSeats;
    }
}
