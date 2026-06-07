// Registration.java
// This class connects a student with a course.
public class Registration {
    // Attributes / data fields
    private String registrationId;
    private String studentId;
    private String courseCode;
    private String semester;

    // Constructor to initialize Registration object
    public Registration(String registrationId, String studentId, String courseCode, String semester) {
        this.registrationId = registrationId;
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.semester = semester;
    }

    // Accessors / getters
    public String getRegistrationId() {
        return this.registrationId;
    }

    public String getStudentId() {
        return this.studentId;
    }

    public String getCourseCode() {
        return this.courseCode;
    }

    public String getSemester() {
        return this.semester;
    }

    // Mutators / setters
    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    // Method to display registration information
    public void displayInfo() {
        System.out.println("Registration ID: " + this.registrationId);
        System.out.println("Student ID: " + this.studentId);
        System.out.println("Course Code: " + this.courseCode);
        System.out.println("Semester: " + this.semester);
    }

    // Method to return a string representation of the registration
    public String toString() {
        return "Reg ID: " + this.registrationId + ", Student: " + this.studentId + ", Course: " + this.courseCode + ", Semester: " + this.semester;
    }
}
