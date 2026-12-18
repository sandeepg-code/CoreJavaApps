package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
    private int id;
    private String name;
    private int age;

    public Employee(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                '}';
    }
}

/**
 * Problem Statement: Group Employees by Age using Java Stream
 * Solution: Use Stream provides Collectors.groupingBy() Method
 */
public class P092_GroupEmployeesByAge {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Ramesh", 30),
                new Employee(2, "Umesh", 28),
                new Employee(3, "Sanjay", 32),
                new Employee(4, "Raj", 30),
                new Employee(5, "Ram", 35),
                new Employee(6, "John", 32),
                new Employee(7, "Kiran", 30)
        );
        System.out.println(employees);

        Map<Integer, List<Employee>> employeesByAge = employees.stream()
                .collect(Collectors.groupingBy(Employee::getAge));
        employeesByAge.forEach((k, v) -> {
            System.out.println("Age: " + k);
            System.out.println("List of employees: " + v);
        });
    }
}
