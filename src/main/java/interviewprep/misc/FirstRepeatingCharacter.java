package interviewprep.misc;

import java.util.LinkedHashMap;
import java.util.stream.Collectors;

/**
 * Source: https://www.youtube.com/@JavaCodeThreads
 */
public class FirstRepeatingCharacter {

    public static void main(String[] args) {
        String str = "Java Code Threads";
        System.out.println(str);

        LinkedHashMap<Character, Long> collect = str.toLowerCase()
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(x -> x, LinkedHashMap::new, Collectors.counting()));
        System.out.println(collect);

        Character character = collect.entrySet().stream().filter(x -> x.getValue() > 1).map(x -> x.getKey()).findFirst().get();
        System.out.println(character);
    }
}
