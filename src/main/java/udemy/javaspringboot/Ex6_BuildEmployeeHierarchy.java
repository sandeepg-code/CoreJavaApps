package udemy.javaspringboot;

/**
 * Build an Employee Hierarchy
 * Build a small employee hierarchy using inheritance.
 * Create an Employee class with these instance variables:
 *      String name
 *      double salary
 * Create this constructor:
 * Employee(String name, double salary)
 * It should initialize the employee's name and salary.
 * Implement:
 * String getRole()
 * For a normal Employee, return:
 * Employee
 * Implement:
 * double calculateBonus()
 * A normal employee receives a bonus equal to 5% of salary.
 * Create a Developer class that extends Employee.
 * Its constructor should accept:
 * Developer(String name, double salary)
 * Use the parent class constructor to initialize the inherited state. *
 * Override getRole() so it returns:
 * Developer
 * Override calculateBonus() so a developer receives 10% of salary.
 * Create a Manager class that also extends Employee.
 * Its constructor should accept:
 * Manager(String name, double salary)
 * Use the parent class constructor to initialize the inherited state.
 * Override getRole() so it returns:
 * Manager
 * Override calculateBonus() so a manager receives 15% of salary.
 *
 * Learning Objective: Use inheritance, constructor chaining with "super", and method overriding to create specialized employee types.
 */

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        // TODO: initialize name and salary
        this.name = name;
        this.salary = salary;
    }

    String getRole() {
        return "Employee"; // TODO
    }

    double calculateBonus() {
        // Calculate 5% of the salary
        return salary * 0.05; // TODO: return 5% of salary
    }
}

class Developer extends Employee {

    Developer(String name, double salary) {
        super(name, salary); // TODO: call the parent constructor correctly
    }

    @Override
    String getRole() {
        return "Developer"; // TODO
    }

    @Override
    double calculateBonus() {
        return salary * 0.1; // TODO: return 10% of salary
    }
}

class Manager extends Employee {

    Manager(String name, double salary) {
        super(name, salary); // TODO: call the parent constructor correctly
    }

    @Override
    String getRole() {
        return "Manager"; // TODO
    }

    @Override
    double calculateBonus() {
        return salary * 0.15; // TODO: return 15% of salary
    }
}

public class Ex6_BuildEmployeeHierarchy {
    public static void main(String[] args) {
        Employee emp = new Employee("Rahul", 5000);
        Developer dev = new Developer("Sandeep", 10000);
        Manager mgr = new Manager("Ankush", 20000);

        System.out.println("Role: " + emp.getRole() + " and Salary: " + emp.salary + " with Bonus: " + emp.calculateBonus());
        System.out.println("Role: " + dev.getRole() + " and Salary: " + dev.salary + " with Bonus: " + dev.calculateBonus());
        System.out.println("Role: " + mgr.getRole() + " and Salary: " + mgr.salary + " with Bonus: " + mgr.calculateBonus());
    }
}
