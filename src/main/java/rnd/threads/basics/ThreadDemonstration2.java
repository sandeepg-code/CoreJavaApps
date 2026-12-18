package rnd.threads.basics;

/**
 * Source: https://cse.iitkgp.ac.in/~dsamanta/java/ch6.htm
 *
 * Using the Runnable interface: A second way to create threads is to make use of the Runnable interface. With this approach, first we have to implements
 * the Runnable interface.
 * Runnable interface is already defined in the system package java.lang with a single method run().
 */
public class ThreadDemonstration2 {

    public static void main(String[] args) {
        ThreadX threadX = new ThreadX();
        Thread tx = new Thread(threadX);

        ThreadY threadY = new ThreadY();
        Thread ty = new Thread(threadY);

        /*ThreadZ threadZ = new ThreadZ();
        Thread tz = new Thread(threadZ);*/
        Thread tz = new Thread(new ThreadZ());

        tx.start();
        ty.start();
        tz.start();

        System.out.println("...Multithreading is over");
    }
}
