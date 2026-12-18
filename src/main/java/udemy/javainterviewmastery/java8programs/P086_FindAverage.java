package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement: Find the Average of a Given List of Numbers using Java 8 Stream
 */
public class P086_FindAverage {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
        System.out.println(numbers);

        double numAvgerage = numbers.stream() // conver the list into stream
                .mapToInt(num -> num.intValue()) // convert the Integer into int
                .average()
                .getAsDouble();
        System.out.println(numAvgerage);

    }
}
