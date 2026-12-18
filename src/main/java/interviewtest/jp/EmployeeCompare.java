package interviewtest.jp;

import java.util.Comparator;
import java.util.List;

import static java.util.stream.Collectors.toList;

public class EmployeeCompare {

    public static void main(String[] args) {
        EmployeeCompare employeeCompare = new EmployeeCompare();
        List<Employee> allEmp = EmployeeData.getEmployees();
        /*employeeCompare.defaultSortEmployee(allEmp);
        System.out.println("\n----------------------------------------------------------");
        employeeCompare.sortEmployeeByName(allEmp);
        System.out.println("\n----------------------------------------------------------");*/
        //employeeCompare.equalsAndHashcodeTest(allEmp);

        System.out.println("\n----------------------------------------------------------");
        employeeCompare.sortEmployeeBySalary(allEmp);
    }

    public void defaultSortEmployee(List<Employee> allEmp) {
        System.out.println("In defaultSortEmployee() . . . ");
        System.out.println("All Employees are " + allEmp.size() + " as listed below.\n" + allEmp);
        List<Employee> sortedEmp = allEmp.stream().sorted().collect(toList());
        System.out.println("Default Sorted by EmpId Employees are " + sortedEmp.size() + " as listed below.\n" + sortedEmp);
    }

    public void sortEmployeeByName(List<Employee> allEmp) {
        System.out.println("In sortEmployeeByName() . . . ");
        System.out.println("All Employees are " + allEmp.size() + " as listed below.\n" + allEmp);
        List<Employee> sortedByName = allEmp.stream().sorted(Comparator.comparing(Employee::getEmpName)).collect(toList());
        System.out.println("Sorted by name Employees are " + sortedByName.size() + " as listed below.\n" + sortedByName);
    }

    public void sortEmployeeBySalary(List<Employee> allEmp) {
        System.out.println("In sortEmployeeBySalary() . . . ");
        System.out.println("All Employees are " + allEmp.size() + " as listed below.\n" + allEmp);
        List<Employee> sortBySalary = allEmp.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .collect(toList());
        System.out.println("Sorted by salary of Employees are " + sortBySalary.size() + " as list below.\n" + sortBySalary);
    }

    public void equalsAndHashcodeTest(List<Employee> allEmp) {
        System.out.println("In equalsAndHashcodeTest() . . .");
        Employee e1 = allEmp.get(0);
        Employee e2 = allEmp.get(6);
        System.out.println(e1 + " :: " + e2);
        System.out.println("------------------------------------------------------------------");
        System.out.println("Is employee names equal() ? " + e1.getEmpName().equals(e2.getEmpName()));
        System.out.println("------------------------------------------------------------------");
        System.out.println("Is employee object equals() ? " + e1.equals(e2));
        System.out.println("------------------------------------------------------------------");
        System.out.println("Is employee object hashCode() ? " + (e1.hashCode() == e2.hashCode()));
        System.out.println("------------------------------------------------------------------");
        System.out.println("Is employee name hashCode() ? " + (e1.getEmpName().hashCode() == e2.getEmpName().hashCode()));
    }

}
