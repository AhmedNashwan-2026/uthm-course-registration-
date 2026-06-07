import java.util.Scanner;

// Main.java
// This is the entry point of the application containing the menu and scanner inputs.
public class Main {
    // Scanner object to read user input
    private static Scanner scanner = new Scanner(System.in);
    // The manager object that holds the system functions
    private static CourseRegistrationSystem system = new CourseRegistrationSystem();

    public static void main(String[] args) {
        // Load sample data before starting the menu
        loadSampleData();

        int choice = -1;
        // do-while loop to show menu repeatedly until user chooses 0
        do {
            System.out.println("\n===== UTHM Course Registration System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. List All Students");
            System.out.println("4. Search Student");
            System.out.println("5. Add Course");
            System.out.println("6. Remove Course");
            System.out.println("7. List All Courses");
            System.out.println("8. Search Course");
            System.out.println("9. Register Student to Course");
            System.out.println("10. Remove Registration");
            System.out.println("11. List All Registrations");
            System.out.println("12. List Registrations by Student");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            // Call helper method to get valid integer input
            choice = getIntInput();

            // Switch statement to handle menu options
            switch (choice) {
                case 1:
                    addStudentMenu();
                    break;
                case 2:
                    removeStudentMenu();
                    break;
                case 3:
                    system.listAllStudents();
                    break;
                case 4:
                    searchStudentMenu();
                    break;
                case 5:
                    addCourseMenu();
                    break;
                case 6:
                    removeCourseMenu();
                    break;
                case 7:
                    system.listAllCourses();
                    break;
                case 8:
                    searchCourseMenu();
                    break;
                case 9:
                    registerStudentMenu();
                    break;
                case 10:
                    removeRegistrationMenu();
                    break;
                case 11:
                    system.listAllRegistrations();
                    break;
                case 12:
                    listRegistrationsByStudentMenu();
                    break;
                case 0:
                    System.out.println("Exiting the system. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 0 to 12.");
            }
        } while (choice != 0); // Repeat if not 0

        scanner.close(); // Close scanner
    }

    // Helper method to load sample data
    private static void loadSampleData() {
        // Add sample students
        system.addStudent(new Student("AI230001", "Ahmad Ali", "ahmad@siswa.uthm.edu.my", "Software Engineering", 2));
        system.addStudent(new Student("AI230002", "Sara Omar", "sara@siswa.uthm.edu.my", "Software Engineering", 2));
        system.addStudent(new Student("AI230003", "Mohammed Hassan", "mohammed@siswa.uthm.edu.my", "Information Technology", 3));

        // Add sample courses
        system.addCourse(new Course("BIK10503", "Software Development", 3, 30));
        system.addCourse(new Course("BIK10703", "Group Project", 3, 25));
        system.addCourse(new Course("BIT10103", "Programming Technique", 3, 35));

        // Add sample registrations
        system.registerStudentToCourse("AI230001", "BIK10503", "Semester 2");
        system.registerStudentToCourse("AI230002", "BIK10703", "Semester 2");
    }

    // Helper method to get integer input safely using try-catch
    private static int getIntInput() {
        int input = -1;
        try {
            // Read line and convert to integer
            String line = scanner.nextLine();
            input = Integer.parseInt(line);
        } catch (Exception e) {
            // Catch error if input is not a number
            // We return -1 so default switch case handles it
        }
        return input;
    }

    // Helper menu for adding a student
    private static void addStudentMenu() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();
        System.out.print("Enter Program: ");
        String program = scanner.nextLine();
        System.out.print("Enter Semester: ");
        int semester = getIntInput();
        if(semester == -1) {
            System.out.println("Invalid semester input.");
            return;
        }

        Student newStudent = new Student(id, name, email, program, semester);
        system.addStudent(newStudent);
    }

    // Helper menu for removing a student
    private static void removeStudentMenu() {
        System.out.print("Enter Student ID to remove: ");
        String id = scanner.nextLine();
        system.removeStudent(id);
    }

    // Helper menu for searching a student
    private static void searchStudentMenu() {
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();
        system.searchStudent(id);
    }

    // Helper menu for adding a course
    private static void addCourseMenu() {
        System.out.println("\n--- Add New Course ---");
        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine();
        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Credit Hour: ");
        int credits = getIntInput();
        if(credits == -1) {
            System.out.println("Invalid credit hour input.");
            return;
        }
        System.out.print("Enter Max Seats: ");
        int maxSeats = getIntInput();
        if(maxSeats == -1) {
            System.out.println("Invalid max seats input.");
            return;
        }

        Course newCourse = new Course(code, name, credits, maxSeats);
        system.addCourse(newCourse);
    }

    // Helper menu for removing a course
    private static void removeCourseMenu() {
        System.out.print("Enter Course Code to remove: ");
        String code = scanner.nextLine();
        system.removeCourse(code);
    }

    // Helper menu for searching a course
    private static void searchCourseMenu() {
        System.out.print("Enter Course Code to search: ");
        String code = scanner.nextLine();
        system.searchCourse(code);
    }

    // Helper menu for registering student to a course
    private static void registerStudentMenu() {
        System.out.println("\n--- Register Student to Course ---");
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();
        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();
        System.out.print("Enter Semester (e.g., Semester 2): ");
        String semester = scanner.nextLine();

        system.registerStudentToCourse(studentId, courseCode, semester);
    }

    // Helper menu for removing a registration
    private static void removeRegistrationMenu() {
        System.out.print("Enter Registration ID to remove: ");
        String regId = scanner.nextLine();
        system.removeRegistration(regId);
    }

    // Helper menu for listing registrations by student
    private static void listRegistrationsByStudentMenu() {
        System.out.print("Enter Student ID to list registrations: ");
        String studentId = scanner.nextLine();
        system.listRegistrationsByStudent(studentId);
    }
}
