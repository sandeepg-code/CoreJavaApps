package rnd.stream.practice1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Source: https://blog.devgenius.io/15-practical-exercises-help-you-master-java-stream-api-3f9c86b1cf82
 */
public class LegacyToStreamMain {

    public static void main(String[] args) {
        LegacyToStreamMain legacyToStreamMain = new LegacyToStreamMain();
        List<Employee> employeeData = ListOfEmployeeData.getListOfEmployees();

        // Task1
        Map<String, List<Employee>> legacyWayMap = legacyToStreamMain.groupByJobTitle(employeeData);
        Map<String, List<Employee>> streamWayMap = legacyToStreamMain.groupByJobTitleUsingStream(employeeData);
        legacyToStreamMain.displayMapData(legacyWayMap);
        legacyToStreamMain.displayMapData(streamWayMap);

        // Task2
        Double legacyWayCalc = legacyToStreamMain.calculateAverage(employeeData);
        Double streamWayCalc = legacyToStreamMain.calculateAverageUsingStream(employeeData);
        System.out.println("Average Salary Calculation:: Legacy: " + legacyWayCalc + ", Stream: " +streamWayCalc);

    }

    /**
     * Task1: the task is to group an array of employee records into a data map organized by job title
     * @param employees
     * @return
     */
    public Map<String, List<Employee>> groupByJobTitle(List<Employee> employees) {
        Map<String, List<Employee>> resultMap = new HashMap<>();
        for (int i=0; i<employees.size(); i++) {
            Employee e = employees.get(i);
            List<Employee> employeeSubList = resultMap.getOrDefault(e.getTitle(), new ArrayList<Employee>());
            employeeSubList.add(e);
            resultMap.put(e.getTitle(), employeeSubList);
        }
        return resultMap;
    }

    public Map<String, List<Employee>> groupByJobTitleUsingStream(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(Employee::getTitle));
    }

    public void displayMapData(Map<String, List<Employee>> resultMap) {
        System.out.println(resultMap);
    }

    /**
     * Task2: calculate average salary of all employee in the list
     * @param employeeList
     * @return
     */
    public Double calculateAverage(List<Employee> employeeList) {
        int sum = 0;
        int count = 0;
        for (int i = 0; i < employeeList.size(); i++) {
            Employee employee = employeeList.get(i);
            sum += employee.getSalary();
            count++;
        }
        return (double) sum / count;
    }

    public Double calculateAverageUsingStream(List<Employee> employeeList) {
        return employeeList.stream()
                .mapToDouble(e -> e.getSalary())
                .average()
                .getAsDouble();
    }
}
