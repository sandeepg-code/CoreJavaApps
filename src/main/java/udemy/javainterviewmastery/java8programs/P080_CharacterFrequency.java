package udemy.javainterviewmastery.java8programs;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Problem Statement: Find the Frequency of Each Character in a Given String using Java 8 Stream.
 */
public class P080_CharacterFrequency {
    public static void main(String[] args) {

        // Given String
        String input = "Hello World";

        IntStream charsStream = input.chars();
        Map<Character, Long> characterLongMap = charsStream.mapToObj((c) -> (char) c)
                .collect(
                        Collectors.groupingBy(
                                Function.identity(), Collectors.counting()
                        )
                );
        System.out.println(characterLongMap);
    }
}
