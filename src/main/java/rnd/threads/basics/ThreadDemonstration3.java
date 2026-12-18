package rnd.threads.basics;

/**
 * Source: https://cse.iitkgp.ac.in/~dsamanta/java/ch6.htm
 * Life cycle of threads.
 *      New -> Runnable ->  Running -> Blocked -> Runnable -> Running -> Dead
 */
public class ThreadDemonstration3 {
    public static void main(String[] args) {
        int n = 8; // Number of threads
        for (int i=0; i<n; i++) {
            ThreadId threadObj = new ThreadId();
            threadObj.start();
        }
    }
}
