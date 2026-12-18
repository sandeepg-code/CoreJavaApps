package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement: Print Even Numbers from a List using Java 8 Stream
 */
public class P084_EvenNumbers {

    public static void main(String[] args) {

        // Given List of integers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        numbers.stream() // Convert the list into stream
                .filter(num -> num %2 == 0) // filter to add the condition - find even
                .forEach((num) -> System.out.println(num));
    }
}
