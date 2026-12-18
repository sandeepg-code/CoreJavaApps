package udemy.javainterviewmastery.java8programs;

import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Problem Statement: Reverse Each word of String using Java 8 Stream
 */
public class P087_ReverseWords {

    public static void main(String[] args) {

        String input = "Learning Java 8 Stream API";
        System.out.println(input);

        String[] strArray = input.split(" ");
        Stream<String> strStream = Stream.of(strArray);
        String reverseStr = strStream.
                map((word) -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(reverseStr);

        // Refactoring the code.
        String reverseStr2 = Stream.of(input.split(" "))
                .map((word) -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.joining(" "));
        System.out.println(reverseStr2);
    }
}
