package udemy.javaspringboot;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Learning Objective: Use the Stream API, Comparator and Optional to filter, sort, group and summarize a list of records.
 */
record EmployeeRec(String name, String department, double salary) {}

class EmployeeReport {

    static List<String> namesInDepartment(List<EmployeeRec> employees, String department) {
        List<String> names = employees
                .stream()
                .filter(emp -> emp.department().equalsIgnoreCase(department))
                .map(EmployeeRec::name)
                .sorted(Comparator.naturalOrder())
                .toList();
        return names;
    }

    static Map<String, Double> averageSalaryByDepartment(List<EmployeeRec> employees) {
        Map<String, Double> avgSalary = employees
                .stream()
                .collect(Collectors.groupingBy(
                        EmployeeRec::department, // 1. Group by Department
                        Collectors.averagingDouble(EmployeeRec::salary) // 2. Calculate average salary for each group
                ));
        return avgSalary;
    }

    static Optional<EmployeeRec> highestPaid(List<EmployeeRec> employees) {
        Optional<EmployeeRec> maxSalary = employees
                .stream()
                .max(Comparator.comparingDouble(EmployeeRec::salary));
        return maxSalary;
    }

    static List<EmployeeRec> sortedBySalaryDescending(List<EmployeeRec> employees) {
        List<EmployeeRec> sortBySalary = employees
                .stream()
                .sorted(Comparator
                        .comparingDouble(EmployeeRec::salary).reversed()
                        .thenComparing(EmployeeRec::name))
                .toList();

        return sortBySalary;
    }
}


public class Ex11_EmployeeReportStreamsComparatorsOptional {
    public static void main(String[] args) {
        System.out.println("In Exercise 11 for Employee Report using the Streams, Comparators and Optional");

        List<EmployeeRec> employees = List.of(
                // IT Department
                new EmployeeRec("Rahul Sharma", "IT", 85000.0),
                new EmployeeRec("Gourav Patel", "IT", 92000.0),
                new EmployeeRec("Ananya Rao", "IT", 78000.0),
                new EmployeeRec("Riya Sen", "IT", 95000.0),

                // HR Department
                new EmployeeRec("Ajay Verma", "HR", 65000.0),
                new EmployeeRec("Vince Smith", "HR", 72000.0),
                new EmployeeRec("David Miller", "HR", 68000.0),

                // Finance Department
                new EmployeeRec("Vikram Malhotra", "Finance", 110000.0),
                new EmployeeRec("Neha Gupta", "Finance", 105000.0)
        );

        System.out.println("\n-------------------- :: Names in Department :: ---------------------------");
        System.out.println(EmployeeReport.namesInDepartment(employees, "IT"));

        System.out.println("\n------------------- :: Average Salary :: ----------------------------");
        EmployeeReport.averageSalaryByDepartment(employees).forEach( (dept, salary) -> System.out.printf("Department %s | Average %.2f%n", dept, salary));

        System.out.println("\n------------------ :: Highest Paid :: -----------------------------");
        System.out.println(EmployeeReport.highestPaid(employees));
        System.out.println(EmployeeReport.highestPaid(List.of()));

        System.out.println("\n------------------ :: Sort by Salary Descending :: -----------------------------");
        //System.out.println(EmployeeReport.sortedBySalaryDescending(employees));
        EmployeeReport.sortedBySalaryDescending(employees).forEach(emp -> System.out.printf("%s ($%.2f)%n", emp.name(), emp.salary()));
    }
}
