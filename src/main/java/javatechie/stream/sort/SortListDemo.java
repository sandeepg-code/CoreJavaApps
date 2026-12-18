package javatechie.stream.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortListDemo {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(8);
        list.add(3);
        list.add(12);
        list.add(4);
        System.out.println(list);

        Collections.sort(list); // Default ASC sort.
        System.out.println(list);

        Collections.reverse(list); // DESC Sort.
        System.out.println(list);

        // Using Lambda Expression
        System.out.println(" ------ Using Lambda Expression -------- ");
        list.stream().sorted().forEach(t-> System.out.println(t)); // ASC Sort.
        System.out.println("---- reverse -------");
        list.stream().sorted(Comparator.reverseOrder()).forEach(t-> System.out.println(t)); // DESC Sort.

        

    }
}
