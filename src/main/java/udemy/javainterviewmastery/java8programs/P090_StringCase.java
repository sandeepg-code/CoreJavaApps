package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement: Convert a List of Strings to Uppercase and Lowercase using Java 8 Stream
 */
public class P090_StringCase {

    public static void main(String[] args) {

        List<String> fruits = Arrays.asList("Apple", "Banana", "Mango", "cherry", "Orange");
        System.out.println(fruits);

        List<String> fruitsUpperCase = fruits.stream()
                .map((w) -> w.toUpperCase()) // Using Lambda expression
                .toList();
        System.out.println(fruitsUpperCase);

        List<String> fruitsLowerCase = fruits.stream()
                .map(String::toLowerCase) // Using Method Reference
                .toList();
        System.out.println(fruitsLowerCase);
    }
}
