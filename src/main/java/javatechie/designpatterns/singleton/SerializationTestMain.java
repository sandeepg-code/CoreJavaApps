package javatechie.designpatterns.singleton;

import java.io.*;

public class SerializationTestMain {

    public static void main(String[] args) throws IOException {
        Singleton instance1 = Singleton.INSTANCE;

        String SINGLETON_SER = "singleton.ser";

        // Serialize the instance
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SINGLETON_SER))) {
            oos.writeObject(instance1);
        }

        // Deserialize the instance
        /*try (ObjectInputStream ois = new ObjectInputStream(new FilterInputStream(SINGLETON_SER)) {
            //instance2 = (Singleton) ois.readObject();
        }*/

        // Verify that both instances are the same
        /*System.out.println("Instance 1 hash: " + instance1.hashCode());
        System.out.println("Instance 2 hash: " + instance2.hashCode());
        System.out.println("Are both instances same ? " + (instance1 == instance2));*/

    }
}
