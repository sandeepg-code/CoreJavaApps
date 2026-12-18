package docs.tutorials.collection.generics;

public class Box2<T> {

    private T t;

    public void set(T t) { this.t = t; }
    public T getT() { return t; }

    public <U extends Number> void inspect(U u) {
        System.out.println("T: " + t.getClass().getName());
        System.out.println("U: " + u.getClass().getName());
    }

    public static void main(String[] args) {
        Box2<Integer> integerBox = new Box2<>();
        integerBox.set(new Integer(10));
        //integerBox.inspect("Some Text");    // Error: this is still String!
        integerBox.inspect(new Integer(11));

    }

}
