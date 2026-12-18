package interviewtest.jp;

import java.util.ArrayList;
import java.util.List;

public class EmployeeData {

    public static List<Employee> getEmployees() {
        List<Employee> emps = new ArrayList<>();

        Employee e1 = new Employee();
        e1.setEmpId(1);
        e1.setEmpName("Sandeep");
        e1.setDept("Software");
        e1.setSalary(5000);
        emps.add(e1);

        Employee e2 = new Employee();
        e2.setEmpId(21);
        e2.setEmpName("Rahul");
        e2.setDept("Aerospace");
        e2.setSalary(79000);
        emps.add(e2);

        Employee e3 = new Employee();
        e3.setEmpId(8);
        e3.setEmpName("Shweta");
        e3.setDept("Banking");
        e3.setSalary(25000);
        emps.add(e3);


        Employee e4 = new Employee();
        e4.setEmpId(5);
        e4.setEmpName("Pravin");
        e4.setDept("Infra");
        e4.setSalary(20000);
        emps.add(e4);

        Employee e5 = new Employee();
        e5.setEmpId(12);
        e5.setEmpName("Kiran");
        e5.setDept("Entertainment");
        e5.setSalary(65000);
        emps.add(e5);

        Employee e6 = new Employee();
        e6.setEmpId(7);
        e6.setEmpName("Vishal");
        e6.setDept("Media");
        e6.setSalary(63000);
        emps.add(e6);

        Employee e7 = new Employee();
        e7.setEmpId(15);
        e7.setEmpName("Sandeep");
        e7.setDept("Media");
        e7.setSalary(29000);
        emps.add(e7);

        return emps;
    }
}
