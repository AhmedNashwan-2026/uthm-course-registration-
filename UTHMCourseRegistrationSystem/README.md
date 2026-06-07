# UTHM Course Registration System

**Course Code:** BIK10503  
**Course Name:** Software Development  
**Group:** Group 1  

## Description
A simple Java console application developed for managing university course registrations. It demonstrates fundamental Object-Oriented Programming principles and data structure management using basic arrays without relying on external databases or advanced Java collections.

## Features
- Add, Remove, List, and Search Students
- Add, Remove, List, and Search Courses
- Register students to courses with validation (duplicate checks, max seats)
- List all registrations or filter by specific student
- Error-handled menu input to prevent crashes

## OOP Concepts Used
- **Classes and Objects:** `Person`, `Student`, `Course`, `Registration`, `CourseRegistrationSystem`, `Main`
- **Encapsulation:** Private attributes with public getters and setters
- **Inheritance:** `Student` extends `Person`, utilizing the `super` keyword
- **Data Structure:** Fixed-size 1D arrays for managing records
- **Control Flow:** if-else, switch, for-loops, do-while loops, try-catch

## Folder Structure
```
UTHMCourseRegistrationSystem/
├── src/
│   ├── Main.java
│   ├── Person.java
│   ├── Student.java
│   ├── Course.java
│   ├── Registration.java
│   └── CourseRegistrationSystem.java
├── docs/
│   ├── report.md
│   ├── presentation_slides_content.md
│   ├── uml_class_diagram_text.md
│   └── screenshots_guide.md
├── README.md
├── run.bat
└── run.sh
```

## How to Compile
Open a terminal in the root directory (`UTHMCourseRegistrationSystem`) and run:
```bash
javac src/*.java
```

## How to Run
After compiling, run the main class:
```bash
java -cp src Main
```
*Alternatively, you can double-click `run.bat` (Windows) or execute `./run.sh` (Linux/Mac).*

## How to Explain the Project (For Group Members)
- **Member 1:** Focus on `Main.java` and overall flow. Explain the do-while loop and try-catch.
- **Member 2:** Focus on `Person.java` and `Student.java`. Explain inheritance and the `super` keyword.
- **Member 3:** Focus on `Course.java` and `Registration.java`. Explain encapsulation (getters/setters).
- **Member 4 & 5:** Focus on the array logic in `CourseRegistrationSystem.java` (add/remove logic, shifting arrays).
- **Member 6:** Focus on the validation logic in the `registerStudentToCourse` method.
- **Member 7:** Run the demo and show how the system meets all objectives.
