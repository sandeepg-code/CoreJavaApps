package javatechie.designpatterns.singleton;

import java.lang.reflect.Constructor;

public class ReflectionTestMain {

    public static void main(String[] args) {
        Singleton singleton1 = Singleton.INSTANCE;

        try {
            Constructor<?>[] declaredConstructors = Singleton.class.getDeclaredConstructors();
            for (Constructor<?> constructor : declaredConstructors) {
                constructor.setAccessible(true); // breaking
                Singleton singleton2 = (Singleton) constructor.newInstance();
                singleton2.perform();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        singleton1.perform();
    }
}
