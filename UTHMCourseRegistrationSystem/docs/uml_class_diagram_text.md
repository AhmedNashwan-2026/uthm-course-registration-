# UML Class Diagram (Text-Based)

```text
+---------------------------------------------------+
|                     Person                        |
+---------------------------------------------------+
| - name: String                                    |
| - email: String                                   |
+---------------------------------------------------+
| + Person(name: String, email: String)             |
| + getName(): String                               |
| + getEmail(): String                              |
| + setName(name: String): void                     |
| + setEmail(email: String): void                   |
| + displayInfo(): void                             |
+---------------------------------------------------+
                         ^
                         | extends
                         |
+---------------------------------------------------+
|                    Student                        |
+---------------------------------------------------+
| - studentId: String                               |
| - program: String                                 |
| - semester: int                                   |
+---------------------------------------------------+
| + Student(studentId, name, email, program, sem)   |
| + getStudentId(): String                          |
| + getProgram(): String                            |
| + getSemester(): int                              |
| + setStudentId(studentId: String): void           |
| + setProgram(program: String): void               |
| + setSemester(semester: int): void                |
| + displayInfo(): void                             |
| + toString(): String                              |
+---------------------------------------------------+

+---------------------------------------------------+
|                     Course                        |
+---------------------------------------------------+
| - courseCode: String                              |
| - courseName: String                              |
| - creditHour: int                                 |
| - maxSeats: int                                   |
+---------------------------------------------------+
| + Course(courseCode, courseName, credits, max)    |
| + getCourseCode(): String                         |
| + getCourseName(): String                         |
| + getCreditHour(): int                            |
| + getMaxSeats(): int                              |
| + setCourseCode(courseCode: String): void         |
| + setCourseName(courseName: String): void         |
| + setCreditHour(creditHour: int): void            |
| + setMaxSeats(maxSeats: int): void                |
| + displayInfo(): void                             |
| + toString(): String                              |
+---------------------------------------------------+

+---------------------------------------------------+
|                  Registration                     |
+---------------------------------------------------+
| - registrationId: String                          |
| - studentId: String                               |
| - courseCode: String                              |
| - semester: String                                |
+---------------------------------------------------+
| + Registration(regId, studentId, course, sem)     |
| + getRegistrationId(): String                     |
| + getStudentId(): String                          |
| + getCourseCode(): String                         |
| + getSemester(): String                           |
| + setRegistrationId(regId: String): void          |
| + setStudentId(studentId: String): void           |
| + setCourseCode(courseCode: String): void         |
| + setSemester(semester: String): void             |
| + displayInfo(): void                             |
| + toString(): String                              |
+---------------------------------------------------+

+---------------------------------------------------+
|            CourseRegistrationSystem               |
+---------------------------------------------------+
| - students: Student[]                             |
| - courses: Course[]                               |
| - registrations: Registration[]                   |
| - studentCount: int                               |
| - courseCount: int                                |
| - registrationCount: int                          |
+---------------------------------------------------+
| + addStudent(student: Student): void              |
| + removeStudent(studentId: String): void          |
| + listAllStudents(): void                         |
| + searchStudent(studentId: String): void          |
| + addCourse(course: Course): void                 |
| + removeCourse(courseCode: String): void          |
| + listAllCourses(): void                          |
| + searchCourse(courseCode: String): void          |
| + registerStudentToCourse(...): void              |
| + removeRegistration(registrationId: String): void|
| + listAllRegistrations(): void                    |
| + listRegistrationsByStudent(studentId): void     |
+---------------------------------------------------+
                         ^
                         | uses
                         |
+---------------------------------------------------+
|                      Main                         |
+---------------------------------------------------+
| - scanner: Scanner                                |
| - system: CourseRegistrationSystem                |
+---------------------------------------------------+
| + main(args: String[]): void                      |
| - loadSampleData(): void                          |
| - getIntInput(): int                              |
| - addStudentMenu(): void                          |
| - removeStudentMenu(): void                       |
| - searchStudentMenu(): void                       |
| - addCourseMenu(): void                           |
| - removeCourseMenu(): void                        |
| - searchCourseMenu(): void                        |
| - registerStudentMenu(): void                     |
| - removeRegistrationMenu(): void                  |
| - listRegistrationsByStudentMenu(): void          |
+---------------------------------------------------+
```
