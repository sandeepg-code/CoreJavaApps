package javatechie.parallelstream;

import javatechie.mapreduce.Employee;
import javatechie.mapreduce.EmployeeDatabase;

import java.util.List;
import java.util.stream.IntStream;

public class ParallelStreamExample {

    public static void main(String[] args) {

        long start = 0;
        long end = 0;
        /*
        start = System.currentTimeMillis();
        IntStream.range(1,20000).forEach(System.out::print);
        end = System.currentTimeMillis();
        //System.out.println("\nPlain Stream took time ( " + end + " - " + start + "):" + (end - start));
        System.out.println("\nPlain Stream took time: " + (end - start));

        System.out.println("******************************************************");
        // Parallel Stream code.
        start = System.currentTimeMillis();
        IntStream.range(1,20000).parallel().forEach(System.out::print);
        end = System.currentTimeMillis();
        //System.out.println("\nParallel Stream took time ( " + end + " - " + start + "):" + (end - start));
        System.out.println("\nParallel Stream took time: " + (end - start));
        */

        /*IntStream.range(1,10).forEach(x -> {
                System.out.println("Thread: " + Thread.currentThread().getName() + " : " + x);
            });

        IntStream.range(1,10).parallel().forEach(x -> {
            System.out.println("Thread Parallel: " + Thread.currentThread().getName() + " : " + x);
        });*/

        List<Employee> employees = EmployeeDatabase.getEmployees();

        start = System.currentTimeMillis();
        double salaryWithStream = employees.stream().map(Employee::getSalary).mapToDouble(i -> i).average().getAsDouble();
        end = System.currentTimeMillis();
        System.out.println("\n Normal Stream execution time: " + (end - start) + " Average Salary: " + salaryWithStream);

        start = System.currentTimeMillis();
        double parallelDouble = employees.parallelStream().map(Employee::getSalary).mapToDouble(i -> i).average().getAsDouble();
        end = System.currentTimeMillis();
        System.out.println("\n Parallel Stream execution time: " + (end - start) + " Average Salary: " + parallelDouble);

    }
}
