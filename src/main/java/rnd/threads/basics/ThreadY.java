package rnd.threads.basics;

public class ThreadY implements Runnable {
    @Override
    public void run() {
        for(int j = 1; j <= 5; j++) {
            System.out.println("Thread Y with j = "+ 2*j);
        }
        System.out.println("Exiting Thread Y ...");
    }
}
