package rnd.threads.basics;

/**
 * Demonstration of thread class method: getID()
 * Java Code for thread creation by extending the Thread class
 */
public class ThreadId extends Thread {

    public void run() {
        try {
            // Displaying the thread that is running
            System.out.println("Thread " + Thread.currentThread().getId() + " is running");
        } catch (Exception e) {
            // Throwing an exception
            System.out.println("Exception is caught");
        }
    }
}
