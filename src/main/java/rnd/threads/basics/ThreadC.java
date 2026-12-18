package rnd.threads.basics;

public class ThreadC extends Thread {

    @Override
    public void run() {
        for (int k=0; k<=5; k++) {
            System.out.println("From Thread B with k = " + (2*k-1));
        }
        System.out.println("==>Exiting from Thread C . . . ");
    }

}
