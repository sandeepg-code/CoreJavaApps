package javatechie.stream.sort;

import javax.swing.text.html.parser.Entity;
import java.util.*;

public class SortMapDemo {

    public static void main(String[] args) {

        Map<String, Integer> map = new HashMap<>();
        map.put("eight",8);
        map.put("four",4);
        map.put("ten",10);
        map.put("two",2);

        // Traditional Approach - to iterate the Map using Map.Entry to List.
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(map.entrySet());
        Collections.sort(entries, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                return o1.getKey().compareTo(o2.getKey());
            }
        });
        /*for (Map.Entry<String, Integer> entry : entries)
            System.out.println(entry.getKey() + " : " + entry.getValue());*/

        // Lambda Expression Approach
        Collections.sort(entries, (o1, o2) -> o1.getKey().compareTo(o2.getKey()));
        System.out.println("---------- Using Lambda Expression -----------");
        for (Map.Entry<String, Integer> entry : entries)
            System.out.println(entry.getKey() + " : " + entry.getValue());

        // Optimized Lambda Expression
        System.out.println("---------- Optimized By Map.Entry Method Reference ------------------");
        map.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(System.out::println);
        System.out.println("--------------- comparing by Map Value ------------ ");
        map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
        System.out.println("--------------- reverse comparing by Map Value ------------ ");
        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);

    }
}
