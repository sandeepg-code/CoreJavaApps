package javatechie.pre.functionalinterface.demo;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

public class SupplierDemo /*implements Supplier<String>*/ {

    /*@Override
    public String get() {
        return "Hi Java Techie";
    }*/

    public static void main(String[] args) {

        // Traditional Approach
       /* Supplier<String> supplier = new SupplierDemo();
        System.out.println(supplier.get());*/

        // Lambda Expression Approach.
        /*Supplier<String> supplier = () -> { return "Hi Java Techie";};*/
        Supplier<String> supplier = () ->  "Hi Java Techie";
        //System.out.println(supplier.get());

        /*List<String> list1 = Arrays.asList("a", "b");*/
        List<String> list1 = Arrays.asList();
        System.out.println(list1.stream().findAny().orElseGet(supplier)); // If list1 is empty then supplier default value will print -- Hi Java Techie.


    }
}
