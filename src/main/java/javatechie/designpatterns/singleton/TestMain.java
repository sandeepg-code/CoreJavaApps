package javatechie.designpatterns.singleton;

public class TestMain {

    public static void main(String[] args) {
        Singleton singleton1 = Singleton.INSTANCE;
        singleton1.perform();

        Singleton singleton2 = Singleton.INSTANCE;
        singleton1.perform();

        System.out.println(singleton1.hashCode() == singleton2.hashCode());

    }
}
