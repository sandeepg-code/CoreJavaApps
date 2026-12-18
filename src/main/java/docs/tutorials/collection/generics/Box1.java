package docs.tutorials.collection.generics;

/**
 *
 * @param <T> the type of value being boxed.
 */
public class Box1<T> {

    // T stands for Type
    private T t;

    public Box1() {  }

    public Box1(T t) { this.t = t; }

    public T getT() { return t; }

    public void setT(T t) { this.t = t; }

    public void doSomeStringProcessing() {
        System.out.println("In doSomeStringProcessing() . . . ");
        String str = (String) getT();
        System.out.println(str);
    }

    public void doSomeIntegerProcessing() {
        System.out.println("In doSomeIntegerProcessing() . . . ");
        Integer integer = (Integer) getT();
        System.out.println(integer);
    }

    @Override
    public String toString() { return "Box1{" + "t=" + t + '}'; }
}
