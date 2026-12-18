package book.modernjava8.ch5;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PythagoreanTriple {

    public static void main(String[] args) {
        PythagoreanTriple pythagoreanTriple = new PythagoreanTriple();
        pythagoreanTriple.formingPythagoreanTriple1();
        System.out.println("------------------------------------------");
        pythagoreanTriple.formingPythagoreanTriple2();
    }

    private void formingPythagoreanTriple1() {

        Stream<int[]> pythagoreanTriples = IntStream.rangeClosed(1, 100)
                .boxed()
                .flatMap(a -> IntStream.rangeClosed(a, 100)
                        .filter(b -> Math.sqrt(a * a + b * b) % 1 == 0)
                        .mapToObj(b -> new int[]{a, b, (int) Math.sqrt(a * a + b * b)})
                );
        pythagoreanTriples.limit(5)
                .forEach(t-> System.out.println(t[0] + ", " + t[1] + ", " + t[2]));

    }

    /**
     * Possible Optimize way to make your code more compact is to generate all triples
     * of the form (a*a, b*b, a*a+b*b) and then filter the ones that match your criteria.
     *
    **/
    private void formingPythagoreanTriple2() {

        Stream<double[]> pythagoreanTriples = IntStream.rangeClosed(1, 100)
                .boxed()
                .flatMap(a -> IntStream.rangeClosed(a, 100)
                        .mapToObj(b -> new double[]{a, b, Math.sqrt(a * a + b * b)})
                        //.peek(t->System.out.println(t[0] + ", " + t[1] + ", " + t[2] + " = " + t[2]%1))
                        .filter(t -> t[2] % 1 == 0)
                );
        pythagoreanTriples.limit(5)
                .forEach(t-> System.out.println(t[0] + ", " + t[1] + ", " + t[2]));

    }
}
