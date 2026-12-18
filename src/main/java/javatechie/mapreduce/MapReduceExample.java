package javatechie.mapreduce;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MapReduceExample {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(3,7,8,1,5,9);
        System.out.println(numbers);

        // Traditional Approach to get sum of integers.
        int sum = 0;
        for (int num:numbers) {
            sum += num;
        }
        System.out.println(sum);

        // Using Stream - Lambda Expression
        int sum1=numbers.stream().mapToInt(i->i).sum();
        System.out.println(sum1);

        // Using Reduce method
        Integer reduceSum = numbers.stream().reduce(0, (a, b) -> a + b);
        System.out.println(reduceSum);

        // USing Reduce Overloaded Method & Method Reference.
        Optional<Integer> reduceSumWithMethodReference = numbers.stream().reduce(Integer::sum);
        System.out.println(reduceSumWithMethodReference.get());

        // Perform multiplication using reduce method.
        Integer reduceMultiple = numbers.stream().reduce(1, (a, b) -> a * b);
        System.out.println(reduceMultiple);

        Integer maxValue = numbers.stream().reduce(0, (a, b) -> a > b ? a : b);
        System.out.println(maxValue);

        Integer maxValueWithMethodReference = numbers.stream().reduce(Integer::max).get();
        System.out.println(maxValueWithMethodReference);

        List<String> words = Arrays.asList("corejava", "spring", "hibernate");
        System.out.println(words);

        // Get the longest String.
        String longestString = words.stream().reduce((word1, word2) -> word1.length() > word2.length() ? word1 : word2).get();
        System.out.println(longestString);

        // get the Employee whose grade is A.
        // get average salary.
        double averageSalary = EmployeeDatabase.getEmployees().stream()
                .filter(employee -> employee.getGrade().equalsIgnoreCase("A"))
                .map(employee -> employee.getSalary())
                .mapToDouble(i -> i)
                .average().getAsDouble();
        System.out.println(averageSalary);

        // get the Employee whose grade is A.
        // get the Salary Sum.
        double salarySum = EmployeeDatabase.getEmployees().stream()
                .filter(employee -> employee.getGrade().equalsIgnoreCase("A"))
                .map(employee -> employee.getSalary())
                .mapToDouble(i -> i)
                .sum();
        System.out.println(salarySum);

    }
}
