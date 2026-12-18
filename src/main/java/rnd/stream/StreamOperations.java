package rnd.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

/**
 * Source: https://www.oracle.com/technical-resources/articles/java/ma14-java-se-8-streams.html
 *
 * Getting Started with Streams.
 *  "Stream is a sequence of elements from a source that supports aggregate operations."
 *      >> Sequence of elements: A stream provides an interface to a sequenced set of values of a specific element type.
 *                  However, streams don't actually store elements; they are computed on demand.
 *      >> Source:  Streams consume from a data-providing source such as collections, arrays, or I/O resources.
 *      >> Aggregate operations: Streams support SQL-like Operations and common operations from functional programming languages, such as
 *                  "filters", "map", "reduce", "find", "match", "sorted", and so on.
 *
 * Furthermore, stream operations have two fundamental characteristics that make them very different from collection operations:
 *      1. Pipelining:
 *             Many stream operations return a stream themselves. This allows operations to be chained to form a larger pipeline.
 *             This enables certain optimizations, such as "laziness" and "short-circuiting".
 *      2. Internal iteration:
 *              In contrast to collections, which are iterated explicitly (external iteration), stream operations do the iteration behind the scenes for you.
 *
 */
public class StreamOperations {

    public static void main(String[] args) {
        new StreamOperations().streamOperations();
    }

    /**
     * Stream Operations: Exploiting Streams to Process Data.
     *  The "Stream" interface in java.util.stream.Stream defines many operations, which can be grouped in two categories.
     *      1. "filter", "sorted", and "map" which can be connected together to form a pipeline.
     *      2. "collect" which closed the pipeline and returned a result.
     *
     *  Stream Operations that can be connected are called "intermediate operations". They can be connected together because their return type is a Stream.
     *  Operations that close a stream pipeline are called "terminal operations". They produce a result from a pipeline such as a "List", an "Integer", or even "void" (any non-Stream type).
     *
     *  You might be wondering why the distinction is important. Well, intermediate operations do not perform any processing until a terminal operation is invoked on the stream pipleline;
     *  they are "lazy". This is because intermediate operations can usually be "merged" and processed into a single pass by the terminal operation.
     *
     *  We use limit(2) which uses short-circuiting, because we need to process only part of the stream, not all of it, to return result. This is similar to evaluating a large Boolean
     *  expression chained with the "and" operator: as soon as one expression returns false, we can deduce that the whole expression is "false" without evaluating all of it. Here, the
     *  operation "limit" returns a stream of size 2.
     */
    private void streamOperations() {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8);
        System.out.println(numbers);
        List<Integer> twoEvenSquares = numbers.stream()
                .filter(n->{
                    System.out.println("filtering " + n);
                    return n%2 == 0;
                })
                .map(n->{
                    System.out.println("mapping " + n);
                    return n*n;
                })
                .limit(2)   // limit(2) uses short-circuiting;
                .collect(toList());
        System.out.println(twoEvenSquares);
    }
}
