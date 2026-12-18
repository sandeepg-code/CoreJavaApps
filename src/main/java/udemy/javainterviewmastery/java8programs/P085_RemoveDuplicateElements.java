package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement: Remove Duplicate Elements from a List using Java 8 Stream
 */
public class P085_RemoveDuplicateElements {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        System.out.println(numbers);

        List<Integer> distinctNumbers = numbers.stream()
                .distinct()
                .toList();
        System.out.println(distinctNumbers);

        List<String> fruits = Arrays.asList("apple", "orange", "apple", "banana");
        System.out.println(fruits);

        List<String> distinctFruits = fruits.stream()
                .distinct()
                .toList();
        System.out.println(distinctFruits);


    }
}
