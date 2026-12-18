package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Problem Statement: Find the Second Largest Number in the List of Integers using Java 8 Streams
 */
public class P082_FindSecondLargestNumber {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 35, 50, 50, 75, 65);
        System.out.println(numbers);

        Integer secondLargest = numbers.stream()
                .distinct()
                .sorted(Comparator.reverseOrder()) // 75, 65, 50, 35, 20, 10
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondLargest);
    }
}
