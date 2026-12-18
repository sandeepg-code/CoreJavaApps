package rnd.threads.basics;

public class ThreadZ implements Runnable {
    @Override
    public void run() {
            for(int k = 1; k <= 5; k++) {
                System.out.println("Thread Z with k = "+ (2*k-1));
            }
            System.out.println("Exiting Thread Z ...");
    }
}
