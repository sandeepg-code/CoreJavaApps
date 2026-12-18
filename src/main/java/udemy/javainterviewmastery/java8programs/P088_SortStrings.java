package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Problem Statement: Sort the List of Strings in Ascending and Descending Order using Java 8 Stream
 */
public class P088_SortStrings {

    public static void main(String[] args) {

        List<String> fruits = Arrays.asList("Banana", "Apple", "Mango", "Grapes");
        System.out.println(fruits);

        List<String> naturalSort = fruits.stream()
                .sorted() // Sorts in natural order
                .toList();
        System.out.println(naturalSort);

        List<String> reverseOrder = fruits.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println(reverseOrder);

    }
}
