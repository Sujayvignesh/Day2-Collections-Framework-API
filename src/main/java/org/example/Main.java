
package org.example;

public class Main {

    public static void main(String[] args) {

        EmployeeRepository repository = new EmployeeRepository();

        System.out.println("===== EMPLOYEE COLLECTIONS SYSTEM =====");

        // Adding employees
        System.out.println("\nAdding Employees:");

        repository.addEmployee(new Employee(101, "Sujay", 30000));
        repository.addEmployee(new Employee(102, "Arun", 35000));
        repository.addEmployee(new Employee(103, "Rahul", 40000));

        // Testing duplicate ID
        System.out.println("\nTesting Duplicate ID:");
        repository.addEmployee(new Employee(101, "Kumar", 32000));

        // Testing invalid employee
        System.out.println("\nTesting Invalid Employee:");
        try {
            repository.addEmployee(new Employee(104, "", 25000));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Display sorted employees
        repository.displayAll();

        // Display unique employees
        repository.displayUniqueItems();

        // Search employee
        System.out.println("\nSearching Employee:");
        repository.searchEmployee(102);

        // Testing invalid ID
        System.out.println("\nTesting Invalid Search:");
        repository.searchEmployee(999);

        // Total employee count
        System.out.println("\nTotal Employees: " + repository.size());

        System.out.println("\n===== PROGRAM COMPLETED =====");
    }
}
