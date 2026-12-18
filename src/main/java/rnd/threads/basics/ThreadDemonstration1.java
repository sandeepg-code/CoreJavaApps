package rnd.threads.basics;

/**
 * Source: https://cse.iitkgp.ac.in/~dsamanta/java/ch6.htm
 *
 * Creating and Running a Thread.
 *  There are two ways to define a thread: one is sub classing Thread and other is using the Runnable interface.
 *
 *  Using the sub classing thread: With this method, we have to define a class as a sub-class of the Thread class. This sub-class should contain
 *  a body which will be defined by a method run(). This run() method contains the actual task that the thread should perform.
 *
 *  An instance of this sub-class is then to be created by a new statement, followed by a call to the thread's start() method to have the run() method executed.
 */
public class ThreadDemonstration1 {

    public static void main(String[] args) {
        ThreadA a = new ThreadA();
        ThreadB b = new ThreadB();
        ThreadC c = new ThreadC();
        a.start();
        b.start();
        c.start();
        System.out.println(". . . Multithreading is over.");
    }
}
