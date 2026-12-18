package book.modernjava8.ch5;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntSupplier;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Hopefully, by now you're convinced that streams are powerful and useful to express data-processing queries. You were able to get a
 * stream from a collection using the stream() method.
 * This section shows how you can create a stream from a sequence of values, from an array, from a file, and even from a generative
 * function to create infinite streams!
 */
public class BuildingStreams {

    public static void main(String[] args) {
        BuildingStreams buildingStreams = new BuildingStreams();
        buildingStreams.streamBuildingUsingOf();
        System.out.println("\n-------------------------------------");
        buildingStreams.streamFromNullable();
        System.out.println("-------------------------------------");
        buildingStreams.streamsFromArrays();
        System.out.println("-------------------------------------");
        buildingStreams.streamsFromFile();
        System.out.println("-------------------------------------");
        buildingStreams.streamsFromFunctions_iterate();
        System.out.println("\n-------------------------------------");
        buildingStreams.streamsFromFunctions_generate();
        System.out.println("\n-------------------------------------");
    }

    private void streamBuildingUsingOf() {
        Stream<String> stream = Stream.of("Modern ", "Java ", "In ", "Action");
        stream.map(String::toUpperCase)
                .forEach(System.out::print);

        // you can get an empty stream using the empty() method.
        Stream<String> emptyStream = Stream.empty();
    }

    private void streamFromNullable() {
        String homeValue = System.getProperty("user.home");
        Stream<String> homeValueStream = homeValue == null ? Stream.empty() : Stream.of(System.getProperty("user.home"));

        // Using Stream.ofNullable() you can rewrite this code more simply.
        Stream<String> homeValueStream2 = Stream.ofNullable(System.getProperty("user.home"));

        homeValueStream.forEach(System.out::println);
        homeValueStream2.forEach(System.out::println);

        //System.out.println("All Properties: " + System.getProperties());

        Stream<String> propertyValueStream = Stream.ofNullable(System.getProperty("sun.desktop"));
        propertyValueStream.forEach(System.out::println);

        System.out.println("Env (path): " + System.getenv("path"));
        System.out.println("Env (JAVA_HOME): " + System.getenv("JAVA_HOME"));

        // This pattern can be particularly handy in conjunction with flatMap and a stream of values that may include nullable objects.
        Stream<String> values = Stream.of("config", "user.home", "user", "sun.desktop","java.specification.version")
                .flatMap(key -> Stream.ofNullable(System.getProperty(key)));
        values.forEach(System.out::println);
    }

    /**
     * You can create a stream from an array using the static method Arrays.stream(), which takes
     * an array as parameter.
     */
    private void streamsFromArrays() {
        int[] numbers = {2,3,5,7,11,13};
        System.out.println("Numbers: " + Arrays.toString(numbers));
        int sum = Arrays.stream(numbers).sum();
        System.out.println("Sum " + sum);
    }

    private void streamsFromFile() {
        long uniqueWordsCount = 0;
        List<String> uniqueWords = new ArrayList<>();
        String filePath = "C:\\Sandyz\\Codes\\Intellij_workspace\\CoreJavaApp\\src\\main\\java\\book\\modernjava8\\ch5\\data.txt";
        try (Stream<String> lines = Files.lines(Paths.get(filePath), Charset.defaultCharset())) {
            uniqueWords = lines.flatMap(line->Arrays.stream(line.split(" ")))
                    //.distinct()
                    .filter(word -> word.length() > 12)
                    //.count();
                    .collect(Collectors.toList());
            uniqueWordsCount = uniqueWords.stream().count();

            System.out.println("Unique Word Count: " + uniqueWordsCount);
            System.out.println("Unique Words: " + uniqueWords);
        } catch (IOException e) {
            System.out.println("Exception Occurred while processing file.");
            e.printStackTrace();
        }
    }

    /**
     * Createing Streams from functions: creating infinite streams!
     *  Stream.iterate()
     *  Stream.generate()
     */
    private void streamsFromFunctions_iterate() {
        Stream.iterate(0,n->n+2)
                .limit(4)
                .forEach(t->System.out.print(" " + t));


        // first 20 tuples of the series of Fibonacci tuples.
        System.out.println("\n********* First 20 tuples of Fibonacci Series *********");
        Stream.iterate(new int[]{0,1}, t-> new int[]{t[1], t[0]+t[1]})
                .limit(20)
                .forEach(t->System.out.print("("+t[0]+","+t[1]+")"));

        // To print normal Fibonacci Series, you could use a map to extract only the first element of each tuple.
        System.out.println("\n********* Normal Fibonacci Series ***********");
        Stream.iterate(new int[]{0,1},t->new int[]{t[1],t[0]+t[1]})
                .limit(10)
                .map(t->t[0])
                .forEach(t->System.out.print(t + ", "));

        // In Java 9, the iterate() method was enhanced with support for a predicate.
        System.out.println("\niterate() method with Predicates...");
        IntStream.iterate(0,n->n<100,n->n+4)
                .forEach(t->System.out.print(t+ " "));

        // CAUTION: this code wouldn’t terminate!
        /*System.out.println("\niterate() using filter");
        IntStream.iterate(0,n->n+4)
                .filter(n->n<100)
                .forEach(t->System.out.print(t+" "));*/

        System.out.println("\niterate() using takeWhile...");
        IntStream.iterate(0,n->n+4)
                .takeWhile(n->n<100)
                .forEach(t->System.out.print(t+" "));

    }

    /**
     * generate()
     * Similarly to the method iterate(), the method generate() lets you produce an infinite stream of values computed on demand.
     */
    private void streamsFromFunctions_generate() {

        System.out.println("********* generate() method example.. ********");
        Stream.generate(Math::random)
                .limit(5)
                .forEach(System.out::println);

        /*
        * This object has a mutable state: it tracks the previous Fibonacci element and the current Fibonacci element
        * in two instance variables.
        *
        * iterate() - this uses immutable approach
        * generate() - this uses mutable approach
        * */
        System.out.println("\n generate using Fibonacci...");
        IntSupplier fib = new IntSupplier() {
            private int previous = 0;
            private int current = 1;
            @Override
            public int getAsInt() {
                int oldPrevious = this.previous;
                int nextValue = this.previous + this.current;
                this.previous = this.current;
                this.current = nextValue;
                return oldPrevious;
           }
        };
        IntStream.generate(fib)
                .limit(10)
                .forEach(t->System.out.print(t+", "));

    }
}
