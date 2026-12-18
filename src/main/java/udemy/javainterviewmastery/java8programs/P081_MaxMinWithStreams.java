package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Problem Statement: Find the Maximum Number and Minimum number in a List using Java 8 Stream
 */
public class P081_MaxMinWithStreams {
    public static void main(String[] args) {

        // Giiven a List
        List<Integer> numbers = Arrays.asList(10, 90, 8, 7, 6, 2, 3, 4, 12);
        System.out.println(numbers);

        // Convert list into Stream
        Stream<Integer> numberStream = numbers.stream();
        int maxInt = numberStream.mapToInt((num) -> num.intValue())
                .max()
                .getAsInt();
        System.out.println(maxInt);

        // We can directly using stream as well.
        int maxInt2 = numbers.stream()
                .mapToInt((num) -> num.intValue())
                .max()
                .getAsInt();
        System.out.println(maxInt2);

        // Using Method Reference.
        int maxInt3 = numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .getAsInt();
        System.out.println(maxInt3);

        int minInt = numbers.stream()
                .mapToInt(Integer::intValue)
                .min()
                .getAsInt();
        System.out.println(minInt);


    }
}
