package rnd.threads.basics;

public class ThreadB extends Thread {

    @Override
    public void run() {
        for (int j=0; j<=5; j++) {
            System.out.println("From Thread B with j = " + 2*j);
        }
        System.out.println("==>Exiting from Thread B . . . ");
    }
}
