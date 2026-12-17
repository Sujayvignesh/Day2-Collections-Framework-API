
# Day 2 - Collections Framework API

## About
A Java-based Employee Management System using the Java Collections Framework and custom generic repositories.

## Technologies Used
- Java JDK 25
- IntelliJ IDEA
- Maven
- Git
- GitHub

## Collections Used

### 1. Map
Stores employee records using employee IDs as keys.

### 2. Set
Maintains unique employee records and prevents duplicates.

### 3. Sorted List
Stores employee records in alphabetical order by employee name.

## Project Structure
- Employee.java
- GenericRepository.java
- EmployeeRepository.java
- Main.java

## Input Validation
The application validates:
- Employee ID must be positive.
- Employee name cannot be empty.
- Salary cannot be negative.
- Duplicate employee IDs are not allowed.
- Searching for a missing employee displays a clear error message.

## How to Run
1. Install Java JDK 25 or later.
2. Open the project in IntelliJ IDEA.
3. Navigate to src/main/java/org/example/Main.java.
4. Run the Main class.
5. View the output in the console.

## Expected Result
The program adds employees, prevents duplicate records, displays employees in sorted order, searches by employee ID, and shows clear error messages for invalid input.
