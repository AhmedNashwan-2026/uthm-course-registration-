// CourseRegistrationSystem.java
// This class manages the arrays of students, courses, and registrations.
// It contains all methods to insert, remove, list, search, and validate records.
public class CourseRegistrationSystem {
    // Arrays with fixed maximum sizes. These arrays are used as the data structure.
    private Student[] students = new Student[100];
    private Course[] courses = new Course[50];
    private Registration[] registrations = new Registration[200];

    // Counter variables keep track of how many records are currently stored.
    private int studentCount = 0;
    private int courseCount = 0;
    private int registrationCount = 0;

    // This number is used to generate registration IDs such as REG1000 and REG1001.
    private int registrationNumber = 1000;

    // ------------------------- Student Methods -------------------------

    // This method checks whether a student ID already exists in the students array.
    // It receives a student ID and returns true if the student is found.
    public boolean studentExists(String studentId) {
        return findStudentIndex(studentId) != -1;
    }

    // This method searches for a student ID and returns the index of that student.
    // If the student is not found, the method returns -1.
    public int findStudentIndex(String studentId) {
        // Loop through the used part of the students array only.
        for (int i = 0; i < studentCount; i++) {
            // Compare the stored ID with the input ID while ignoring letter case.
            if (students[i].getStudentId().equalsIgnoreCase(studentId)) {
                return i;
            }
        }
        return -1;
    }

    // This method inserts a new Student object into the students array.
    // It checks the array limit and duplicate student ID before insertion.
    public void addStudent(Student student) {
        // Check whether the students array is already full.
        if (studentCount >= students.length) {
            System.out.println("Error: Student storage is full.");
            return;
        }

        // Check whether the same student ID already exists.
        if (studentExists(student.getStudentId())) {
            System.out.println("Error: Student ID already exists.");
            return;
        }

        // Store the new student at the next available position.
        students[studentCount] = student;
        studentCount++;
        System.out.println("Success: Student added successfully.");
    }

    // This method removes a student based on the student ID.
    // After removing the student, related registrations are also removed to keep data correct.
    public void removeStudent(String studentId) {
        int index = findStudentIndex(studentId);

        // If index is -1, the student does not exist.
        if (index == -1) {
            System.out.println("Error: Student not found.");
            return;
        }

        // Shift all elements after the removed student one position to the left.
        for (int i = index; i < studentCount - 1; i++) {
            students[i] = students[i + 1];
        }

        // Clear the last used position and decrease the student counter.
        students[studentCount - 1] = null;
        studentCount--;

        // Remove all registrations that belong to the removed student.
        removeRegistrationsByStudentId(studentId);

        System.out.println("Success: Student removed successfully.");
    }

    // This method lists all stored students.
    // It uses a for loop to display each student object in the students array.
    public void listAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- List of All Students ---");
        for (int i = 0; i < studentCount; i++) {
            System.out.println((i + 1) + ". " + students[i].toString());
        }
    }

    // This method searches and displays one selected student record.
    // It receives the student ID as the search key.
    public void searchStudent(String studentId) {
        int index = findStudentIndex(studentId);

        if (index != -1) {
            System.out.println("\n--- Student Found ---");
            students[index].displayInfo();
        } else {
            System.out.println("Error: Student not found.");
        }
    }

    // ------------------------- Course Methods -------------------------

    // This method checks whether a course code already exists.
    // It returns true if the course is found and false if it is not found.
    public boolean courseExists(String courseCode) {
        return findCourseIndex(courseCode) != -1;
    }

    // This method searches for a course code and returns the array index.
    // If the course is not found, it returns -1.
    public int findCourseIndex(String courseCode) {
        // Loop through the used part of the courses array.
        for (int i = 0; i < courseCount; i++) {
            if (courses[i].getCourseCode().equalsIgnoreCase(courseCode)) {
                return i;
            }
        }
        return -1;
    }

    // This method inserts a new Course object into the courses array.
    // It checks array limit and duplicate course code before insertion.
    public void addCourse(Course course) {
        if (courseCount >= courses.length) {
            System.out.println("Error: Course storage is full.");
            return;
        }

        if (courseExists(course.getCourseCode())) {
            System.out.println("Error: Course code already exists.");
            return;
        }

        courses[courseCount] = course;
        courseCount++;
        System.out.println("Success: Course added successfully.");
    }

    // This method removes a course based on the course code.
    // Related registrations are also removed because the course no longer exists.
    public void removeCourse(String courseCode) {
        int index = findCourseIndex(courseCode);

        if (index == -1) {
            System.out.println("Error: Course not found.");
            return;
        }

        // Shift all courses after the removed course to the left.
        for (int i = index; i < courseCount - 1; i++) {
            courses[i] = courses[i + 1];
        }

        courses[courseCount - 1] = null;
        courseCount--;

        // Remove all registrations connected to the removed course.
        removeRegistrationsByCourseCode(courseCode);

        System.out.println("Success: Course removed successfully.");
    }

    // This method lists all courses stored in the courses array.
    public void listAllCourses() {
        if (courseCount == 0) {
            System.out.println("No courses found.");
            return;
        }

        System.out.println("\n--- List of All Courses ---");
        for (int i = 0; i < courseCount; i++) {
            System.out.println((i + 1) + ". " + courses[i].toString());
        }
    }

    // This method searches and displays one selected course record.
    public void searchCourse(String courseCode) {
        int index = findCourseIndex(courseCode);

        if (index != -1) {
            System.out.println("\n--- Course Found ---");
            courses[index].displayInfo();
        } else {
            System.out.println("Error: Course not found.");
        }
    }

    // ------------------------- Registration Methods -------------------------

    // This method checks whether a registration ID exists.
    public boolean registrationExists(String registrationId) {
        for (int i = 0; i < registrationCount; i++) {
            if (registrations[i].getRegistrationId().equalsIgnoreCase(registrationId)) {
                return true;
            }
        }
        return false;
    }

    // This method checks whether the same student already registered for the same course.
    // It helps prevent duplicate course registration.
    public boolean isStudentAlreadyRegistered(String studentId, String courseCode) {
        for (int i = 0; i < registrationCount; i++) {
            if (registrations[i].getStudentId().equalsIgnoreCase(studentId) &&
                registrations[i].getCourseCode().equalsIgnoreCase(courseCode)) {
                return true;
            }
        }
        return false;
    }

    // This method counts how many students are currently registered in a selected course.
    // It is used to check whether the course has reached the maximum number of seats.
    public int countStudentsInCourse(String courseCode) {
        int count = 0;

        for (int i = 0; i < registrationCount; i++) {
            if (registrations[i].getCourseCode().equalsIgnoreCase(courseCode)) {
                count++;
            }
        }

        return count;
    }

    // This method generates a unique registration ID.
    // It uses a while loop to avoid duplicated IDs after a registration is removed.
    public String generateRegistrationId() {
        String registrationId;

        do {
            registrationId = "REG" + registrationNumber;
            registrationNumber++;
        } while (registrationExists(registrationId));

        return registrationId;
    }

    // This method registers a student to a selected course.
    // It validates the student, course, duplicate registration, and maximum seats.
    public void registerStudentToCourse(String studentId, String courseCode, String semester) {
        if (registrationCount >= registrations.length) {
            System.out.println("Error: Registration storage is full.");
            return;
        }

        if (!studentExists(studentId)) {
            System.out.println("Error: Student not found. Cannot register.");
            return;
        }

        int courseIndex = findCourseIndex(courseCode);
        if (courseIndex == -1) {
            System.out.println("Error: Course not found. Cannot register.");
            return;
        }

        if (isStudentAlreadyRegistered(studentId, courseCode)) {
            System.out.println("Error: Student is already registered to this course.");
            return;
        }

        Course course = courses[courseIndex];
        int currentStudents = countStudentsInCourse(courseCode);
        if (currentStudents >= course.getMaxSeats()) {
            System.out.println("Error: Course is full. Maximum seats reached.");
            return;
        }

        // Create a new Registration object and insert it into the registrations array.
        String registrationId = generateRegistrationId();
        registrations[registrationCount] = new Registration(registrationId, studentId, courseCode, semester);
        registrationCount++;

        System.out.println("Success: Student registered successfully with ID " + registrationId);
    }

    // This method removes one registration using the registration ID.
    public void removeRegistration(String registrationId) {
        int index = findRegistrationIndex(registrationId);

        if (index == -1) {
            System.out.println("Error: Registration not found.");
            return;
        }

        // Shift all registrations after the removed record to the left.
        for (int i = index; i < registrationCount - 1; i++) {
            registrations[i] = registrations[i + 1];
        }

        registrations[registrationCount - 1] = null;
        registrationCount--;

        System.out.println("Success: Registration removed successfully.");
    }

    // This method finds the index of a registration by registration ID.
    // It returns -1 when the registration does not exist.
    public int findRegistrationIndex(String registrationId) {
        for (int i = 0; i < registrationCount; i++) {
            if (registrations[i].getRegistrationId().equalsIgnoreCase(registrationId)) {
                return i;
            }
        }
        return -1;
    }

    // This method lists all registration records stored in the registrations array.
    public void listAllRegistrations() {
        if (registrationCount == 0) {
            System.out.println("No registrations found.");
            return;
        }

        System.out.println("\n--- List of All Registrations ---");
        for (int i = 0; i < registrationCount; i++) {
            System.out.println((i + 1) + ". " + registrations[i].toString());
        }
    }

    // This method lists the courses registered by one selected student.
    // It receives a student ID and displays only matching registration records.
    public void listRegistrationsByStudent(String studentId) {
        if (!studentExists(studentId)) {
            System.out.println("Error: Student not found.");
            return;
        }

        System.out.println("\n--- Registrations for Student ID: " + studentId + " ---");
        boolean found = false;

        for (int i = 0; i < registrationCount; i++) {
            if (registrations[i].getStudentId().equalsIgnoreCase(studentId)) {
                System.out.println(registrations[i].toString());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No courses registered for this student.");
        }
    }

    // This helper method removes all registrations for a removed student.
    // It uses a while loop because the array changes after each removal.
    private void removeRegistrationsByStudentId(String studentId) {
        int i = 0;

        while (i < registrationCount) {
            if (registrations[i].getStudentId().equalsIgnoreCase(studentId)) {
                // Shift elements left when a matching registration is found.
                for (int j = i; j < registrationCount - 1; j++) {
                    registrations[j] = registrations[j + 1];
                }
                registrations[registrationCount - 1] = null;
                registrationCount--;
            } else {
                i++;
            }
        }
    }

    // This helper method removes all registrations for a removed course.
    // It keeps the registration data valid after a course is deleted.
    private void removeRegistrationsByCourseCode(String courseCode) {
        int i = 0;

        while (i < registrationCount) {
            if (registrations[i].getCourseCode().equalsIgnoreCase(courseCode)) {
                // Shift elements left when a matching registration is found.
                for (int j = i; j < registrationCount - 1; j++) {
                    registrations[j] = registrations[j + 1];
                }
                registrations[registrationCount - 1] = null;
                registrationCount--;
            } else {
                i++;
            }
        }
    }
}
