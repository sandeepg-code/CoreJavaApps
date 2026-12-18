package interviewtest.jp;

import java.util.Objects;

public class Employee implements Comparable<Employee> {

    private int empId;
    private String empName;
    private String dept;
    private double salary;

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        System.out.println("equals() hits!");
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return empId == employee.empId && Double.compare(employee.salary, salary) == 0 && Objects.equals(empName, employee.empName) && Objects.equals(dept, employee.dept);
    }

    @Override
    public int hashCode() {
        System.out.println("hashCode() hits!");
        return Objects.hash(empId, empName, dept, salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empId=" + empId +
                ", empName='" + empName + '\'' +
                ", dept='" + dept + '\'' +
                ", salary=" + salary +
                "}\n";
    }

    @Override
    public int compareTo(Employee o) {
        return this.getEmpId() - o.empId;
    }
}
