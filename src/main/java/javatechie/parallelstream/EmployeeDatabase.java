package javatechie.parallelstream;

import javatechie.mapreduce.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EmployeeDatabase {

    public List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();
        for (int i=1;i<=900000; i++) {
            employees.add(new Employee(i, "employee"+i, "A", Double.valueOf(new Random().nextInt(1000*100))));
        }
        return employees;
    }
}
