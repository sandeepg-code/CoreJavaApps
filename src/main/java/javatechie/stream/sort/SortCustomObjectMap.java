package javatechie.stream.sort;

import javatechie.stream.api.example.Employee;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

public class SortCustomObjectMap {

    public static void main(String[] args) {

        // Traditional Approach - Sorting the Custom Object (Employee) in Map.
        Map<Employee, Integer> employeeMap = new TreeMap<>(new Comparator<Employee>() {
            @Override
            public int compare(Employee o1, Employee o2) {
                return (int) (o1.getSalary()-o2.getSalary());
            }
        });
        employeeMap.put(new Employee(176, "Roshan", "IT", 600000), 60);
        employeeMap.put(new Employee(388, "Bikash", "CIVIL", 900000),90);
        employeeMap.put(new Employee(470, "Bimal", "DEFENCE", 500000),50);
        employeeMap.put(new Employee(624, "Sourav", "CORE", 400000),40);
        employeeMap.put(new Employee(255, "Pravin", "SOCIAL", 1200000),120);
        System.out.println("--------------- Traditional Approach - Map Sort by Salary -------------- ");
        System.out.println(employeeMap);

        // Using Lambda Expression Approach.
        Map<Employee, Integer> employeeMapLambda = new TreeMap<>( (o1, o2) -> (int) (o2.getSalary()-o1.getSalary()) );
        employeeMapLambda.put(new Employee(176, "Roshan", "IT", 600000), 60);
        employeeMapLambda.put(new Employee(388, "Bikash", "CIVIL", 900000),90);
        employeeMapLambda.put(new Employee(470, "Bimal", "DEFENCE", 500000),50);
        employeeMapLambda.put(new Employee(624, "Sourav", "CORE", 400000),40);
        employeeMapLambda.put(new Employee(255, "Pravin", "SOCIAL", 1200000),120);
        System.out.println("\n------------------ Lambda Expression Approach - Map Sort by Salary DESC ---------------------");
        System.out.println(employeeMapLambda);

        // Using Stream
        System.out.println("---------------- Using Stream and Method Reference to sort MAP by Salary ------------------ ");
        employeeMap.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(Employee::getSalary))).forEach(System.out::println);
        System.out.println("---------------- Using Stream and Method Reference to sort MAP by Name ------------------ ");
        employeeMap.entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(Employee::getName))).forEach(System.out::println);
        /* This Code of "comparingByValue()" will give error as the Value = Primitive type and not Object.
        employeeMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.comparing(Employee::getName))).forEach(System.out::println);*/

    }
}
