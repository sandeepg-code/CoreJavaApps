package javatechie.stream.sort;

import javatechie.stream.api.example.Database;
import javatechie.stream.api.example.Employee;

import javax.xml.crypto.Data;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortCustomObjectList {

    public static void main(String[] args) {

        List<Employee> employeeList = Database.getEmployees();
        System.out.println(employeeList);

        // Traditional Approach
        Collections.sort(employeeList, new EmployeeComparator());
        System.out.println("\n-------- Tradition Approach - ASC/DESC SalarySort ----------");
        System.out.println(employeeList);

        // Lambda Expression Approach
        Collections.sort(employeeList, (o1, o2) -> (int) (o1.getSalary() - o2.getSalary()) );
        System.out.println("\n-------- Lambda Expression Approach - ASC/DESC SalarySort ----------");
        System.out.println(employeeList);
        Collections.sort(employeeList, (o1, o2) -> (int) (o2.getSalary() - o1.getSalary()) );
        System.out.println("\n-------- Lambda Expression Approach - DESC SalarySort ----------");
        System.out.println(employeeList);


        // Using Stream API
        System.out.println("\n----------------- Using STREAM API ------------------");
        Database.getEmployees().stream().sorted((o1,o2)-> (int) (o1.getSalary() - o2.getSalary())).forEach(System.out::println);
        System.out.println("----- DESC Salary Sort ------");
        Database.getEmployees().stream().sorted((o1,o2)-> (int) (o2.getSalary() - o1.getSalary())).forEach(System.out::println);

        // Using Comparator method reference in Lambda Expression.
        System.out.println("---------- OPTIMIZED Using Comparator.comparing METHOD REFERENCE ----------");
        Database.getEmployees().stream().sorted(Comparator.comparing(emp->emp.getSalary())).forEach(System.out::println);
        // Further, Optimizing the Comparator - Giving Class Name and Method Name.
        System.out.println("------------------- Further OPTIMIZED COMPARATOR sort by Salary ----------------------");
        Database.getEmployees().stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(System.out::println);
        System.out.println("-------------- sorting by name --------------------");
        Database.getEmployees().stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);
        System.out.println("-------------- sorting by Dept --------------------");
        Database.getEmployees().stream().sorted(Comparator.comparing(Employee::getDept)).forEach(System.out::println);
    }
}

class EmployeeComparator implements Comparator<Employee> {

    @Override
    public int compare(Employee o1, Employee o2) {
        // return (int) (o1.getSalary() - o2.getSalary());
        return (int) (o2.getSalary() - o1.getSalary());     // REVERSE or DESC Salary Order.
    }
}
