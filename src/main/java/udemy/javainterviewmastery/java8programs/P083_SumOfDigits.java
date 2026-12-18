package udemy.javainterviewmastery.java8programs;

import java.util.stream.IntStream;

/**
 * Problem Statement: Find the Sum of All Digits of a Number using Java 8 Stream
 */
public class P083_SumOfDigits {

    public static void main(String[] args) {

        // Given Input
        int input = 12345; // Sum is 15
        System.out.println(input);

        IntStream charsStream = String.valueOf(input).chars();
        int sum = charsStream.map((ch) -> Character.getNumericValue(ch))
                .sum();
        System.out.println(sum);

        // Using Method Reference.
        int sum2 = String.valueOf(input)
                .chars()
                .map(Character::getNumericValue)
                .sum();
        System.out.println(sum2);

    }
}
