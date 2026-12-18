package udemy.javainterviewmastery.java8programs;

import java.util.Arrays;
import java.util.List;

/**
 * Problem Statement: Find the Square of the First Three Even Numbers using Java 8 Stream
 */
public class P089_FindSquare {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(numbers);

        List<Integer> evenSquare = numbers.stream()
                .filter((num) -> num % 2 == 0)
                .map((num) -> num * num)
                .toList();
        System.out.println(evenSquare);

        List<Integer> first3EvenSquare = numbers.stream()
                .filter((n) -> n % 2 == 0)
                .limit(3)
                .map((n) -> n * n)
                .toList();
        System.out.println(first3EvenSquare);
    }
}
