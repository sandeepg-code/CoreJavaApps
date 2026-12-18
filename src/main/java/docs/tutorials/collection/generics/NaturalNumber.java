package docs.tutorials.collection.generics;

public class NaturalNumber<T extends Integer> {
    private T n;

    public NaturalNumber(T n) {
        this.n = n;
    }

    public boolean isEven() {
        return n.intValue() % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println("Bounded Type Parameter Test - NaturalNumber.");
        NaturalNumber<Integer> n1 = new NaturalNumber<>(5);
        System.out.println("Is 5 Even ? " + n1.isEven());
        n1 = new NaturalNumber<>(6);
        System.out.println("Is 6 Even ? " + n1.isEven());
    }
}
