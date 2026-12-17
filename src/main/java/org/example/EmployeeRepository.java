
package org.example;

public class EmployeeRepository extends GenericRepository<Employee> {

    public void addEmployee(Employee employee) {

        if (employee == null) {
            System.out.println("Error: Employee cannot be null.");
            return;
        }

        try {
            add(employee.getId(), employee);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void searchEmployee(int id) {

        try {
            Employee employee = findById(id);
            System.out.println("Employee found: " + employee);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
