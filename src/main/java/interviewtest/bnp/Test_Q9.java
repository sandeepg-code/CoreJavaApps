package interviewtest.bnp;

import java.util.HashSet;

/**
 * What is the output of the following program ?
 *
 */
public class Test_Q9 {

    public static void main(String[] args) {
        HashSet<Animal> s = new HashSet<>();
        s.add(new Animal());
        s.add(new Animal());

        for (Animal a : s) {
            System.out.println(a);
        }
    }
}

class Animal {
    public int I = 12;

    public Animal() {
        I = 13;
    }

    @Override
    public String toString() {
        return "Animal "+ I;
    }
}
