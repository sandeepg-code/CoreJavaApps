package javatechie.pre.functionalinterface.demo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateDemo /*implements Predicate<Integer>*/ {

    /*@Override
    public boolean test(Integer t) {
        if (t%2==0)
            return true;
        else
            return false;
    }*/

    public static void main(String[] args) {
        // Traditional Approach.
       /* Predicate<Integer> predicate = new PredicateDemo();
        System.out.println(predicate.test(3));
        System.out.println(predicate.test(4));*/

        // Lambda Expression Approach.
        /*Predicate<Integer> predicate = (t) -> {
            if (t%2==0)
                return true;
            else
                return false;
        };
        System.out.println(predicate.test(3));
        System.out.println(predicate.test(4));*/

        // Lambda Expression - Optimized Approach.
        Predicate<Integer> predicate = (t) -> (t%2==0);
        /*System.out.println(predicate.test(3));
        System.out.println(predicate.test(4));*/

        List<Integer> list1 = Arrays.asList(1,2,3,4,5);
        //list1.stream().filter(predicate).forEach(t-> System.out.println("print even: " + t));
        list1.stream().filter((t) -> (t%2==0)).forEach(t-> System.out.println("print even: " + t)); // More Optimized.

    }
}
