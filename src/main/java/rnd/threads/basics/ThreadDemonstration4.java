package rnd.threads.basics;

public class ThreadDemonstration4 {
    public static void main(String[] args) {
        int n = 8; // Number of threads
        for (int i=0; i<n; i++) {
            Thread threadObj = new Thread(new ThreadId());
            threadObj.start();
        }
    }
}
