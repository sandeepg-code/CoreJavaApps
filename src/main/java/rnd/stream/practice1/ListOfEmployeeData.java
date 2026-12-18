package rnd.stream.practice1;

import java.util.ArrayList;
import java.util.List;

public class ListOfEmployeeData {

    public static List<Employee> getListOfEmployees() {
        List<Employee> employees = new ArrayList<>();

        Employee e1 = new Employee();
        e1.setId(1);
        e1.setName("Sheldon");
        e1.setTitle("Developer");
        e1.setSalary(5000.00);
        employees.add(e1);

        Employee e2 = new Employee();
        e2.setId(1);
        e2.setName("Kiran");
        e2.setTitle("Manager");
        e2.setSalary(8000.00);
        employees.add(e2);

        Employee e3 = new Employee();
        e3.setId(1);
        e3.setName("Rahul");
        e3.setTitle("Director");
        e3.setSalary(12000.00);
        employees.add(e3);

        Employee e4 = new Employee();
        e4.setId(1);
        e4.setName("Pramit");
        e4.setTitle("QA");
        e4.setSalary(3000.00);
        employees.add(e4);

        return employees;
    }
}
