package howtodoinjava.stream01api;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * Source: https://howtodoinjava.com/java8/java-streams-by-examples/
 *
 * A Stream in Java can be defined as a sequence of elements from a source. Java Streams are designed in such a way that most of the stream operations (called intermediate operations) return a Stream.
 * This helps to create a chain of stream operations. This is called stream pipe-lining.
 *
 * Java streams also support the aggregate or terminal operations on the elements. The aggregate operations are operations that allow us to express common manipulations on stream elements quickly and clearly,
 * for example, finding the max or min element, finding the first element matching giving criteria, and so on.
 *
 * Note that a stream maintains the same ordering of the elements as the ordering in the stream source.
 *
 * 1. What is a Stream? Stream vs Collection ?
 *      At the granular level, the difference between a Collection and a Stream is to do with when the things are computed. A Collection is an in-memory data structure, which holds all the values that
 *      the data structure currently has. Every element in the Collection has to be computed before it can be added to the Collection. While a Stream is conceptually a pipeline, in which elements are
 *      computed on demand.
 *
 *      This concept gives rise to significant programming benefits. The idea is that a user will extract only the values they require from a Stream, and these elements are produced, invisibly to the user,
 *      as and when required. This is a form of a producer-consumer relationship.
 *
 *      In Java, java.util.Stream interface represents a stream on which one or more operations can be performed. Stream operations are either intermediate or terminal.
 *      The terminal operations return a result of a certain type and intermediate operations return the stream itself, so we can chain multiple methods in a row to perform the operation
 *      in multiple steps.
 *
 *      Streams are created on a source, e.g. a java.util.Collection like List or Set. The Map is not supported directly, we can create stream of map keys, values or entries.
 *      Stream operations can either be executed sequentially or parallel. When performed parallelly, it is called a parallel stream.
 *
 *      Based on the above points, a stream is:
 *          - Not a data structure.
 *          - Designed for lambdas.
 *          - Do not support indexed access.
 *          - Can easily be aggregated as arrays or lists.
 *          - Lazy access supported.
 *          - Parallelizable.
 *
 */
public class StreamBuilders {

    public static void main(String[] args) {
        // 2
        /*streamOfIntegers();
        streamOfIntegerArray();
        streamOfList();
        streamGenerateOrIterate();
        streamOfStringCharsOrToken();*/

        // 3
        /*streamCollectors();
        streamCollectToArray();*/

        // 4
        /*streamFilter();
        streamMap();
        streamSorted();
        streamForeach();
        streamCollect();
        streamMatch();
        streamCount();
        streamReduce();*/

        // 5
        /*streamAnyMatch();
        streamFindFirst();*/

        // 6
        streamParallel();
    }

    /**
     * 2. Creating Streams
     *      The given below ways are the most popular different ways to build streams from collections.
     *
     *      2.1. Stream.of()
     *      In the given example, we are creating a stream of a fixed number of integers.
     */
    private static void streamOfIntegers() {
        System.out.println("************************ 2.1. Stream.of() ************************");
        Stream<Integer> stream = Stream.of(1,2,3,4,5,6,7,8,9);
        stream.forEach(p -> System.out.print(p + "\t"));
        System.out.println();
    }

    /**
     *      2.2 Stream.of(array)
     *      In the given example, we are creating a stream from the array. The elements in the stream are taken from the array.
     */
    private static void streamOfIntegerArray() {
        System.out.println("************************ 2.2 Stream.of(array) ************************");
        Stream<Integer> stream = Stream.of( new Integer[]{1,2,3,4,5,6,7,8,9,0} );
        stream.forEach(p -> System.out.print(p + "\t"));
        System.out.println();
    }

    /**
     *      2.3 List.stream()
     *          In the given example, we are creating a stream from the List. The elements in the stream are taken from the List
     */
    private static void streamOfList() {
        System.out.println("************************ 2.3 List.stream() ************************");
        List<Integer> list = new ArrayList<Integer>();
        for (int i=1; i<10; i++) {
            list.add(i);
        }
        Stream<Integer> stream = list.stream();
        stream.forEach(p -> System.out.print(p + "\t"));
        System.out.println();
    }

    /**
     *      2.4 Stream.generate() or Stream.iterate()
     *          In the given example, we are creating a stream from generated elements. This will produce a stream of 20 random numbers.
     *          We have restricted the elements count using limit() function.
     */
    private static void streamGenerateOrIterate() {
        System.out.println("************************ 2.4 Stream.generate() or Stream.iterate() ************************");
        Stream<Integer> randomNumbers = Stream
                .generate(() -> (new Random()).nextInt(100));
        randomNumbers.limit(20)
                .forEach(System.out::println);
        System.out.println();
    }

    /**
     *      2.5 Stream of String chars or token
     *          In the given example, first, we are creating a stream from the characters of a given string.
     *          In the second part, we are creating the stream of tokens received from splitting from a string.
     *
     *          There are some more ways also such as using Stream.Builder or using intermediate operations. We will learn about them
     *          in separate posts from time to time.
     */
    private static void streamOfStringCharsOrToken() {
        System.out.println("************************ 2.5 Stream of String chars or token ************************");
        IntStream stream = "12345_abcdefg".chars();
        stream.forEach(p -> System.out.print(p + "\t"));
        System.out.println();
        // OR
        Stream<String> stream2 = Stream.of("A$B$C$".split("\\$"));
        stream2.forEach(p -> System.out.print(p + "\t"));
        System.out.println();
    }

    /**
     *  3. Stream Collectors
     *      After performing the intermediate operations on elements in the stream, we can collect the processed elements again into a Collection
     *      using the stream Collector method.
     *
     *      3.1 Collect Stream elements to a List
     *          In the given example, first, we are creating a stream on integers 1 to 10. Then we are processing the stream elements to find all even numbers.
     *          At last, we are collecting all even numbers into a List.
     */
    private static void streamCollectors() {
        System.out.println("************************ 3.1 Collect Stream elements to a List ************************");
        List<Integer> list = new ArrayList<Integer>();
        for (int i=1; i<10; i++) {
            list.add(i);
        }
        Stream<Integer> stream = list.stream();
        List<Integer> evenNumbersList = stream.filter(i -> i%2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbersList);
        System.out.println();
    }

    /**
     *      3.2 Collect Stream elements to an Array
     *          The given example is similar to the first example shown above. The only difference is that we are collecting the even numbers in an Array.
     *          There are plenty of other ways also to collect stream into a Set, Map or into multiple ways. Just go through Collectors class and try to keep them in mind.
     */
    private static void streamCollectToArray() {
        System.out.println("************************ 3.2 Collect Stream elements to an Array ************************");
        List<Integer> list = new ArrayList<Integer>();
        for (int i=1; i<10; i++) {
            list.add(i);
        }
        Stream<Integer> stream = list.stream();
        Integer[] evenNumbersArr = stream.filter(i -> i%2 == 0).toArray(Integer[]::new);
        System.out.println(evenNumbersArr);
        Arrays.stream(evenNumbersArr).sorted().forEach(System.out::println);
        System.out.println();
    }

    /**
     *  4. Stream Operations
     *      Stream abstraction has a long list of useful functions. Let us look at a few of them.
     *      Before moving ahead, let us build a List of strings beforehand. We will build our examples on this list so that it is easy to relate and understand.
     */
    private static List<String> getMemberNames() {
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");
        memberNames.add("Dinesh");
        memberNames.add("Pankaj");
        memberNames.add("Kiran");

        return memberNames;
    }

    /**
     *  These core methods have been divided into 2 parts given below:
     *      4.1 Intermediate Operations.
     *          Intermediate operations return the stream itself so you can chain multiple methods calls in a row.
     *          Let's learn important ones.
     *
     *     4.1.1 Stream.filter()
     *          The filter() method accepts a Predicate to filter all elements of the stream. This operation is intermediate which enables us to call another stream operation (e.g. forEach()) on the result.
     */
    private static void streamFilter() {
        System.out.println("************************ 4.1.1 Stream.filter() ************************");
        List<String> memberNames = getMemberNames();
        memberNames.stream()
                .filter( (s) -> s.startsWith("A"))
                .forEach(System.out::println);
        System.out.println();
    }

    /**
     *      4.1.2 Stream.map()
     *          The map() intermediate operation converts each element in the stream into another object via the given function.
     *          The following example converts each string into an UPPERCASE string. But we can use map() to transform an object into another type as well.
     */
    private static void streamMap() {
        System.out.println("************************ 4.1.2 Stream.map() ************************");
        List<String> memberNames = getMemberNames();
        memberNames.stream()
                .filter( (s) -> s.startsWith("A"))
                .map(String::toUpperCase)
                .forEach(System.out::println);
        System.out.println();
    }

    /**
     *      4.1.3 Stream.sorted()
     *          The sorted() method is an intermediate operation that returns a sorted view of the stream. The elements in the stream are sorted in natural order unless we pass a
     *          custom Comparator.
     *          Please note that the sorted() method only creates a sorted view of the stream without manipulating the ordering of the source Collection. In this example, the
     *          ordering of string in the memberNames is untouched.
     */
    private static void streamSorted() {
        System.out.println("************************ 4.1.3 Stream.sorted() ************************");
        List<String> memberNames = getMemberNames();
        memberNames.stream()
                .sorted()
                .map(String::toUpperCase)
                .forEach(System.out::println);
        System.out.println();
    }

    /**
     *      4.2 Terminal operations.
     *          Terminal operations return a result of a certain type after processing all the stream elements.
     *          Once the terminal operation is invoked on a Stream, the iteration of the Stream and any of the chained streams will get started. Once the iteration
     *          is done, the result of the terminal operation is returned.
     *
     *      4.2.1. Stream.forEach()
     *          The forEach() method helps in iterating over all elements of a stream and perform some operation on each of them. The operation to be performed is passed
     *          as the lambda expression.
     */
    private static void streamForeach() {
        System.out.println("************************ 4.2.1. Stream.forEach() ************************");
        List<String> members = getMemberNames();
        members.forEach(System.out::println);
        System.out.println();
    }

    /**
     *      4.2.2 Stream.collect()
     *          The collect() method is used to receive elements from a stream and store them in a collection.
     */
    private static void streamCollect() {
        System.out.println("************************ 4.2.2 Stream.collect() ************************");
        List<String> memberNames = getMemberNames();
        memberNames = memberNames.stream()
                .sorted()
                .map(String::toUpperCase)
                .collect(Collectors.toList());
        System.out.print(memberNames);
        System.out.println();
    }

    /**
     *      4.2.3.  Stream.match()
     *          Various matching operations can be used to check whether a given predicate matches the stream elements. All of these matching operations
     *          are terminal and return a boolean result.
     */
    private static void streamMatch() {
        System.out.println("************************ 4.2.3.  Stream.match() ************************");
        List<String> memberNames = getMemberNames();

        boolean matchedResult = memberNames.stream()
                .anyMatch((s) -> s.startsWith("A"));
        System.out.println(matchedResult);

        matchedResult = memberNames.stream()
                .allMatch((s) -> s.startsWith("A"));
        System.out.println(matchedResult);

        matchedResult = memberNames.stream()
                .noneMatch((s) -> s.startsWith("A"));
        System.out.println(matchedResult);

        System.out.println();
    }

    /**
     *      4.2.4   Stream.count()
     *          The count() is a terminal operation returning the number of elements in the stream as a long value.
     */
    private static void streamCount() {
        System.out.println("************************ 4.2.4   Stream.count() ************************");
        List<String> memberNames = getMemberNames();
        long totalMatched = memberNames.stream()
                .filter((s) -> s.startsWith("A"))
                .count();
        System.out.println(totalMatched);
        System.out.println();
    }

    /**
     *      4.2.5   Stream.reduce().
     *          The reduce() method performs a reduction on the elements of the stream with the given function.
     *          The result is an Optional holding the reduced value.
     *          In the given example, we are reducing all the strings by concatenating them using a separator #.
     */
    private static void streamReduce() {
        System.out.println("************************ 4.2.4   Stream.count() ************************");
        List<String> memberNames = getMemberNames();
        Optional<String> reduced = memberNames.stream()
                        .reduce((s1, s2) -> s1 + "#" + s2 );
        reduced.ifPresent(System.out::println);
        System.out.println(memberNames);
        System.out.println();
    }

    /**
     *      5. Stream Short-circuit Operations
     *          Though stream operations are performed on all elements inside a collection satisfying a Predicate, it is often desired to break the operation
     *          whenever a matching element is encountered during iteration.
     *
     *          In external iteration, we will do with the if-else block. In the internal iterations such as in streams, there
     *          are certain methods we can use for this purpose.
     *
     *     5.1. Stream.anyMatch()
     *          The anyMatch() will return true once a condition passed as predicate satisfies. Once a matching value is found,
     *          no more elements will be processed in the stream.
     *          In the given example, as soon as a String is found starting with the letter 'A', the stream will end and the
     *          result will be returned.
     */
    private static void streamAnyMatch() {
        System.out.println("************************ 5.1. Stream.anyMatch() ************************");
        List<String> memberNames = getMemberNames();
        boolean matched = memberNames.stream()
                .anyMatch((s) -> s.startsWith("A"));
        System.out.println(matched);
        System.out.println();

    }

    /**
     *      5.2. Stream.findFirst()
     *          The findFirst() method will return the first element from the stream and then it will not process
     *          any more elements.
     */
    private static void streamFindFirst() {
        System.out.println("************************ 5.2. Stream.findFirst() ************************");
        List<String> members = getMemberNames();
        String firstMatchedName = members.stream()
                                .filter((s) -> s.startsWith("L"))
                                .findFirst()
                                .get();
        System.out.println(firstMatchedName);
        System.out.println();
    }

    /**
     *      6. Parallel Stream
     *          With the Fork/Join Framework added in Java SE 7, we have efficient machinery for implementing parallel
     *          operations in our applications.
     *
     *          But implementing a fork/join framework is itself a complex task, and if not done right; it is a source
     *          of complex multi-threading bugs having the potential to crash the application. With the introduction of
     *          internal iterations, we got the possibility of operations to be done in parallel more efficiently.
     *
     *          To enable parallelism, all we have to do is to create a parallel stream, instead of a sequential stream.
     *          And to surprise, this is really very easy.
     *
     *          In any of the above-listed stream examples, anytime we want to do a particular job using multiple threads in
     *          parallel cores, all we have to call parallelStream() method instead of stream() method.
     *
     *          A key driver for Stream APIs is making parallelism more accessible to developers. While the Java platform
     *          provides strong support for concurrency and parallelism already, developers face unnecessary impediments in
     *          migrating their code from sequential to parallel as needed.
     *
     *          Therefore, it is important to encourage idioms that are both sequential-and-parallel-friendly. This is
     *          facilitated by shifting the focus towards describing what computation should be performed, rather that how
     *          it should be performed.
     *
     *          It is also important to strike the balance between making parallelism easier but not going so far as to make
     *          it invisible. Making parallelism transparent would introduce non-determinism and the possibility of data races
     *          where users might not expect it.
     */
    private static void streamParallel() {
        System.out.println("************************ 6. Parallel Stream ************************");
        List<Integer> list = new ArrayList<>();
        for (int i=1; i<10; i++) {
            list.add(i);
        }

        // Here creating a parallel stream
        Stream<Integer> stream = list.parallelStream();

        Integer[] evenNumbersArr = stream.filter(i -> i%2 == 0).toArray(Integer[]::new);
        System.out.println(evenNumbersArr);
        System.out.println(Arrays.toString(evenNumbersArr));
        System.out.println();
    }

}
