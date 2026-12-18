package docs.tutorials.collection.generics;

import java.util.Arrays;

public class GenericMain {

    public static void main(String[] args) {
        //boxDemo();
        //genericBoxDemo();
        //orderedPairDemo();
        //genericMethodUtilDemo();
        genericMethodBoundedTypeParameterDemo();
    }

    public static void boxDemo() {
        Box box = new Box();
        System.out.println("Setting String in Box.");
        box.setObject("Sandeep");
        System.out.println("Getting String: " + box.getObject());
        box.processStringInBox();


        System.out.println("Setting Integer in Box.");
        box.setObject(12);
        System.out.println("Getting Integer: " + box.getObject());
        //box.processStringInBox(); // this will give error.
    }

    public static void genericBoxDemo() {
        System.out.println(" ==== Generic Box1<T> Demo ==== ");
        Box1<String> stringBox = new Box1<>();
        stringBox.setT("Sandeep");
        stringBox.doSomeStringProcessing();
        //stringBox.doSomeIntegerProcessing(); // this will give error

        Box1<Integer> integerBox = new Box1<>();
        integerBox.setT(21);
        //integerBox.doSomeStringProcessing(); // this will give error
        integerBox.doSomeIntegerProcessing();
    }

    public static void orderedPairDemo() {
        System.out.println(" ======= Ordered Pair Demo ======== ");
        Pair<String, Integer> p1 = new OrderedPair<>("Even", 8);
        Pair<String, String> p2 = new OrderedPair<>("Hello ","Sandeep!");
        System.out.println("p1: " + p1.toString());
        System.out.println("p2: " + p2.toString());

        Pair<String, Box1<Integer>> pBox = new OrderedPair<>("Primes", new Box1<Integer>(2));
        System.out.println("pBox: " + pBox.toString());
    }

    public static void genericMethodUtilDemo() {
        System.out.println( " ======== Generic Methods Demo ======== ");
        Pair<Integer, String> p1 = new OrderedPair<>(1, "apple");
        Pair<Integer, String> p2 = new OrderedPair<>(2, "pear");
        boolean same = Util.<Integer, String>compare(p1,p2);    // Type is explicitly provided here.
        System.out.println("Same: " + same);

        /* The type has been explicitly provided. Generally, this can be left out and the compiler will infer the type that is needed: */
        Pair<Integer, String> p3 = new OrderedPair<>(1, "apple");
        Pair<Integer, String> p4 = new OrderedPair<>(2, "pear");
        same = Util.compare(p3,p4);
        System.out.println("Same: " + same);

        same = Util.compare(p1,p3);         // Compiler will infer the type that is needed. This is "Type Inference".
        System.out.println("Same: " + same);

        same = Util.compare(p2,p4);         // Compiler will infer the type that is needed. This is "Type Inference".
        System.out.println("Same: " + same);

        /*
        "Type Inference"
            This feature, known as type inference, allows you to invoke a generic method as an ordinary method, without specifying a type between angle brackets.
        */
    }

    public static void genericMethodBoundedTypeParameterDemo() {
        System.out.println("======== Generic Methods and Bounded Type Parameters ========== ");
        Integer intArray[] = {2, 3, 5 ,8, 12, 15, 19};
        Integer checkNum = 16;
        System.out.println("Integers: " + Arrays.toString(intArray));
        System.out.println("check Int: " + checkNum);
        int result = countGreaterThan(intArray, checkNum);
        System.out.println("Result: " + result);
    }

    private static <T extends Comparable<T>> int countGreaterThan(T[] anArray, T elem) {
        int count = 0;
        for (T e : anArray)
            if (e.compareTo(elem) > 0)
                ++count;
        return count;
    }
}
