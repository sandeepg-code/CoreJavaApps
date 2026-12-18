package javatechie.pre.functionalinterface.demo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ConsumerDemo /*implements Consumer<Integer>*/ {

    // Below is traditional approach.
    /*@Override
    public void accept(Integer integer) {
        System.out.println("Printing Integer: " + integer );
    }*/

    public static void main(String[] args) {
        // Lambda Expression Approach.
        /*Consumer<Integer> consumer = (integer) -> System.out.println("Printing Integer: " + integer );
        consumer.accept(12);*/

        List<Integer> listInts = Arrays.asList(1,2,3,4,5);
        /*listInts.stream().forEach((consumer));*/
        listInts.stream().forEach(t -> System.out.println("Print: " + t)); // Passing Consumer Function directly.
    }
}
